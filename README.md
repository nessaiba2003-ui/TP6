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
