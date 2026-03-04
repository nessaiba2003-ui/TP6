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

<img width="908" height="688" alt="image" src="https://github.com/user-attachments/assets/bfd1046f-d2d1-4e5e-b581-360a33e2a30f" />
<img width="1143" height="724" alt="image" src="https://github.com/user-attachments/assets/51194ef7-df8d-49fa-8be6-93489759178b" />
<img width="895" height="397" alt="image" src="https://github.com/user-attachments/assets/0d38a621-0e93-40ce-b8c9-791654456f13" />
<img width="934" height="742" alt="image" src="https://github.com/user-attachments/assets/75a35ce1-a1ba-4a43-95db-3d65bba6534d" />
<img width="1067" height="724" alt="image" src="https://github.com/user-attachments/assets/9aa8afaf-679d-4082-81e4-e1078d09125a" />
<img width="994" height="387" alt="image" src="https://github.com/user-attachments/assets/90b0da7c-1a36-4615-9bd7-3973a74ee5dd" />
<img width="709" height="237" alt="image" src="https://github.com/user-attachments/assets/23042b66-83ac-4b2b-a80d-b4ab1ce3677c" />
<img width="1821" height="803" alt="image" src="https://github.com/user-attachments/assets/98e38186-1d8b-44ee-80b9-77610268eedd" />
<img width="1846" height="494" alt="image" src="https://github.com/user-attachments/assets/188d32f1-2121-4dc2-8510-16d8e186aac9" />
<img width="767" height="815" alt="image" src="https://github.com/user-attachments/assets/37816c7d-3d72-433f-b138-696009058f1c" />
<img width="759" height="553" alt="image" src="https://github.com/user-attachments/assets/703fd243-51a5-47fa-b891-cf3161e65ce1" />
<img width="1056" height="885" alt="image" src="https://github.com/user-attachments/assets/4115e418-f7bc-4318-8b36-3875aba03cdb" />
<img width="1246" height="697" alt="image" src="https://github.com/user-attachments/assets/05dbe703-fd77-4d1d-9f85-9db214bca1ca" />
<img width="1004" height="690" alt="image" src="https://github.com/user-attachments/assets/394a1d85-709a-48b1-9450-f53c98d47992" />
<img width="1192" height="731" alt="image" src="https://github.com/user-attachments/assets/36f68871-f0be-415a-8db6-5b9cdc620571" />
<img width="1168" height="525" alt="image" src="https://github.com/user-attachments/assets/7b7849d8-f202-49a0-b689-3baff191b73f" />
<img width="1303" height="691" alt="image" src="https://github.com/user-attachments/assets/e49194e0-f49d-4696-9783-ba81955fd696" />
<img width="1837" height="347" alt="image" src="https://github.com/user-attachments/assets/413e27cf-6529-4fc9-a408-b6780c52a0cf" />
<img width="1137" height="833" alt="image" src="https://github.com/user-attachments/assets/8dd2ab53-c5bb-4b20-b1e8-941f0f7b65f1" />
<img width="1060" height="582" alt="image" src="https://github.com/user-attachments/assets/ea4efdc6-487e-4ab7-81dc-9f928874a760" />
<img width="1054" height="848" alt="image" src="https://github.com/user-attachments/assets/61800600-4b19-4770-917d-7818fa1852a9" />
<img width="1021" height="523" alt="image" src="https://github.com/user-attachments/assets/0f127544-6a6e-453c-afa5-b2459f8368af" />

<img width="877" height="430" alt="image" src="https://github.com/user-attachments/assets/b8371ecc-6137-4e0c-afb9-bb28d7171a14" />
<img width="1003" height="694" alt="image" src="https://github.com/user-attachments/assets/aee7a79d-33b3-41fb-bd52-2503084d1e50" />
<img width="792" height="593" alt="image" src="https://github.com/user-attachments/assets/19d35bea-33eb-445c-82ed-08cec52164b1" />











