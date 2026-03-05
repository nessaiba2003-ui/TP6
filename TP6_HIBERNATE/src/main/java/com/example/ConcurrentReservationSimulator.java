package com.example;

import com.example.model.Reservation;
import com.example.model.Salle;
import com.example.model.Utilisateur;
import com.example.service.ReservationService;
import com.example.service.ReservationServiceImpl;

import javax.persistence.EntityManagerFactory;
import javax.persistence.OptimisticLockException;
import javax.persistence.Persistence;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;

public class ConcurrentReservationSimulator {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("optimistic-locking-demo");
    private static final ReservationService reservationService = new ReservationServiceImpl(emf);

    public static void main(String[] args) throws InterruptedException {
        initData();

        simulateConcurrentReservationConflict();

        // Réinitialisation des données
        initData();

        System.out.println("\n___ Test de simulation d'un conflit avec retry ___");
        simulateConcurrentReservationConflictWithRetry();

        //  l'EntityManagerFactory cloturée
        emf.close();
    }

    private static void initData() {
        Utilisateur utilisateur1 = new Utilisateur("Ahmadi", "Nouhaila", "nouhaila.ahmadi@example.com");
        Utilisateur utilisateur2 = new Utilisateur("Salmi", "Ahmed", "ahmed@example.com");

        Salle salle = new Salle("Salle A10", 30);
        salle.setDescription("Salle de réunion équipée d'une Tv tactile");

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("optimistic-locking-demo");
        try {
            var em = emf.createEntityManager();
            em.getTransaction().begin();

            em.persist(utilisateur1);
            em.persist(utilisateur2);
            em.persist(salle);

            Reservation reservation = new Reservation(
                    LocalDateTime.now().plusDays(1).withHour(10).withMinute(0),
                    LocalDateTime.now().plusDays(1).withHour(12).withMinute(0),
                    "Réunion d'équipe"
            );
            reservation.setUtilisateur(utilisateur1);
            reservation.setSalle(salle);

            em.persist(reservation);

            em.getTransaction().commit();
            em.close();

            System.out.println("Les données sont initialisées avec succès");
            System.out.println("Réservation créée : " + reservation);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void simulateConcurrentReservationConflict() throws InterruptedException {
        Optional<Reservation> reservationOpt = reservationService.findById(1L);
        if (!reservationOpt.isPresent()) {
            System.out.println("Réservation non trouvée");
            return;
        }

        Reservation reservation = reservationOpt.get();
        System.out.println("Réservation récupérée : " + reservation);

        CountDownLatch latch = new CountDownLatch(1);

        Thread thread1 = new Thread(() -> {
            try {
                // Attente
                latch.await();

                // Premier thread : modification du motif
                Reservation r1 = reservationService.findById(1L).get();
                System.out.println("Thread 1 : Réservation récupérée, version = " + r1.getVersion());

                Thread.sleep(1000);

                r1.setMotif("Réunion d'équipe modifiée par Thread 1");
                try {
                    reservationService.update(r1);
                    System.out.println("Thread 1 : La réservation a été mise à jour avec succès ");
                } catch (OptimisticLockException e) {
                    System.out.println("Thread 1 : Conflit de verrouillage optimiste détecté ");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        Thread thread2 = new Thread(() -> {
            try {
                latch.await();

                Reservation r2 = reservationService.findById(1L).get();
                System.out.println("Thread 2 : Réservation récupérée, version = " + r2.getVersion());

                r2.setDateDebut(r2.getDateDebut().plusHours(1));
                r2.setDateFin(r2.getDateFin().plusHours(1));

                try {
                    reservationService.update(r2);
                    System.out.println("Thread 2 : Réservation mise à jour avec succès ");
                } catch (OptimisticLockException e) {
                    System.out.println("Thread 2 : Conflit de verrouillage optimiste détecté ");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // Démarrage des threads
        thread1.start();
        thread2.start();

        // Libération du latch pour que les deux threads commencent en même temps
        latch.countDown();

        // Attendre que les deux threads terminent
        thread1.join();
        thread2.join();

        // Vérification de l'état final de la réservation
        Optional<Reservation> finalReservationOpt = reservationService.findById(1L);
        finalReservationOpt.ifPresent(r -> {
            System.out.println("\nÉtat final de la réservation :");
            System.out.println("ID : " + r.getId());
            System.out.println("Motif : " + r.getMotif());
            System.out.println("Date début : " + r.getDateDebut());
            System.out.println("Date fin : " + r.getDateFin());
            System.out.println("Version : " + r.getVersion());
        });
    }

    private static void simulateConcurrentReservationConflictWithRetry() throws InterruptedException {
        OptimisticLockingRetryHandler retryHandler = new OptimisticLockingRetryHandler(reservationService, 3);

        CountDownLatch latch = new CountDownLatch(1);

        Thread thread1 = new Thread(() -> {
            try {
                latch.await();

                retryHandler.executeWithRetry(1L, r -> {
                    System.out.println("Thread 1 : Modification du motif");
                    r.setMotif("Réunion d'équipe modifiée par Thread 1");

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            } catch (Exception e) {
                System.out.println("Thread 1 : Exception finale : " + e.getMessage());
            }
        });

        Thread thread2 = new Thread(() -> {
            try {
                latch.await();

                retryHandler.executeWithRetry(1L, r -> {
                    System.out.println("Thread 2 : Modification des dates");
                    r.setDateDebut(r.getDateDebut().plusHours(1));
                    r.setDateFin(r.getDateFin().plusHours(1));
                });
            } catch (Exception e) {
                System.out.println("Thread 2 : Exception finale : " + e.getMessage());
            }
        });

        thread1.start();
        thread2.start();

        latch.countDown();

        thread1.join();
        thread2.join();


        Optional<Reservation> finalReservationOpt = reservationService.findById(1L);
        finalReservationOpt.ifPresent(r -> {
            System.out.println("\n L'état final de la réservation avec retry :");
            System.out.println("ID : " + r.getId());
            System.out.println("Motif : " + r.getMotif());
            System.out.println("Date début : " + r.getDateDebut());
            System.out.println("Date fin : " + r.getDateFin());
            System.out.println("Version : " + r.getVersion());
        });
    }
}



