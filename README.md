Verrouillage Optimiste avec JPA/Hibernate

##  Description

Ce TP pratique vous permet de maîtriser le concept de **verrouillage optimiste** (optimistic locking) dans les applications Java utilisant JPA/Hibernate, en particulier dans le contexte des systèmes de réservation où plusieurs utilisateurs peuvent tenter de réserver la même ressource simultanément.

##  Objectifs du TP

-  Comprendre le concept de verrouillage optimiste (optimistic locking)
-  Implémenter l'optimistic locking avec l'annotation `@Version` dans JPA/Hibernate
-  Simuler un conflit de réservation concurrent
-  Gérer les exceptions `OptimisticLockException`
-  Mettre en place une stratégie de retry pour résoudre les conflits

##  Prérequis

- Java 11 ou supérieur
- Maven 
- JPA/Hibernate
## But
Compréhension du mécanisme de versionnement avec @Version
Détection des conflits de concurrence via OptimisticLockException
Implémentation d'une stratégie de retry efficace
Gestion correcte des exceptions dans une application concurrente
## Avantages et Inconvénients
       ## Avantages
Meilleure performance que le verrouillage pessimiste
Pas de blocage des ressources
Idéal pour les lectures fréquentes et écritures rares

       ## Inconvénients
Risque d'échec des transactions en cas de conflits fréquents
Nécessite une stratégie de retry
Complexité accrue de l'application

<img width="939" height="703" alt="image" src="https://github.com/user-attachments/assets/88d0f70e-50b9-4edb-b203-a04e5b84f705" />
<img width="1029" height="729" alt="image" src="https://github.com/user-attachments/assets/114c42bd-4f0f-4bc1-a686-6ad33e89d99b" />
<img width="924" height="394" alt="image" src="https://github.com/user-attachments/assets/7e179c9f-6205-4bfb-be73-3b39f6b4168d" />
<img width="1125" height="697" alt="image" src="https://github.com/user-attachments/assets/1216d048-aa59-43a2-8ab5-c4725c0be621" />
<img width="1104" height="296" alt="image" src="https://github.com/user-attachments/assets/c2e364b8-d0e2-4953-924b-7758fc97e6c7" />
<img width="1466" height="625" alt="image" src="https://github.com/user-attachments/assets/46688902-69ca-40fb-9576-d67366c1ec4b" />
<img width="1082" height="657" alt="image" src="https://github.com/user-attachments/assets/24f4770d-e2bf-4890-842f-9ba50295936e" />
<img width="1800" height="552" alt="image" src="https://github.com/user-attachments/assets/90caf8e9-d4e8-4092-b72a-02dec39a06ad" />
<img width="1725" height="504" alt="image" src="https://github.com/user-attachments/assets/43cc949f-2c37-4ac2-9fb7-7749e42b6688" />
<img width="957" height="794" alt="image" src="https://github.com/user-attachments/assets/5ae1b943-a514-47bc-9f8c-1269c9e0991d" />
<img width="943" height="505" alt="image" src="https://github.com/user-attachments/assets/28728fd4-d42d-4d39-b6a1-d508f5afa659" />
<img width="1092" height="833" alt="image" src="https://github.com/user-attachments/assets/2c73d8d6-2221-403a-85b6-549d7760681f" />
<img width="850" height="100" alt="image" src="https://github.com/user-attachments/assets/64f8de12-d08a-4d57-8a59-e8f4265baed4" />
<img width="1150" height="657" alt="image" src="https://github.com/user-attachments/assets/b0c41cd5-e444-45eb-a92a-87b6788a768c" />
<img width="1744" height="788" alt="image" src="https://github.com/user-attachments/assets/6236112f-a7ee-480d-a454-2510028127de" />

<img width="1032" height="459" alt="image" src="https://github.com/user-attachments/assets/196bc1e9-76c4-4565-a6e7-97b49756ce94" />
<img width="967" height="557" alt="image" src="https://github.com/user-attachments/assets/d856ad8d-8b72-426d-ab27-ea7359a64f24" />
<img width="1217" height="869" alt="image" src="https://github.com/user-attachments/assets/af6e16e4-e4b9-433e-8a9a-e3b999824f6d" />
<img width="917" height="469" alt="image" src="https://github.com/user-attachments/assets/69b2958c-a93e-46bc-9447-6d6ff8d8dcd3" />
<img width="1014" height="496" alt="image" src="https://github.com/user-attachments/assets/bd138c27-4e0f-4bca-a3ed-abe32e3bde35" />
<img width="1075" height="852" alt="image" src="https://github.com/user-attachments/assets/6d2f31da-5c37-4d36-b804-090a64c67c49" />
<img width="1262" height="502" alt="image" src="https://github.com/user-attachments/assets/3dd412ef-a93b-462f-b2f5-2470b17d7cb4" />













