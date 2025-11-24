# **Projet : Simulation d'un Système de Pompiers**

## _Projet universitaire de Programmation et Conception_

---

# **Présentation générale**

Ce projet implémente une **simulation complète d’un système dynamique** où différents types d’entités (feux, pompiers, nuages, obstacles…) interagissent sur une **grille en pixel-art**.

Chaque tour de simulation met à jour la position des entités, propage le feu, déplace les pompiers, applique des règles physiques simplifiées, et redessine la grille graphiquement grâce à JavaFX.

L’objectif pédagogique était de :

- Concevoir une architecture modulaire et extensible
- Séparer proprement les responsabilités
- Utiliser des **patrons de conception** pertinents
- Appliquer les **principes SOLID**
- Construire un moteur de simulation réutilisable
- Produire une interface graphique claire et interactive

---

# **Fonctionnalités principales**

### ✔ Simulation dynamique en temps réel

- Propagation du feu
- Déplacement autonome de pompiers
- Gestion des obstacles (routes, montagnes, rochers)
- Intervention motorisée (camion de pompier)
- Extinction automatique des feux

### ✔ Interface graphique JavaFX

- Grille pixel-art
- Boutons de contrôle : Jouer / Pause / Restart / Step
- Paramétrage dynamique des entités
- Améliorations visuelles (grass, bordures, ligne de grille)

### ✔ Configuration flexible

L’utilisateur peut choisir :

- nombre de feux
- nombre de pompiers
- nombre de camions
- nombre de montagnes
- nombre de routes
- nombre de "rockery"
- nombre de nuages

---

# **Architecture générale du projet**

Le projet est organisé en packages clairs et cohérents :

```
model/
    elements/               // Toutes les entités du monde
        ExtinguishFire/     // Pompiers, camion, nuages
        Flammable/          // Feu
        Obstacle/           // Route, montagne, rocher
    services/               // Logique métier (chemins, propagation...)
    Visitor/                // Pattern Visitor
    initialization/         // Builder + Director
    world/                  // Le GameBoard principal
view/
    FirefighterGrid.java    // Affichage graphique
controller/
    Controller.java         // Contrôleur MVC
util/
    Position.java           // Objet position immutable
```

---

# 🧱 **UML du projet**

Voici le diagramme UML complet :

![Diagramme UML](https://uml.planttext.com/plantuml/png/nLXDRziu4BthLn3jeGvQU_Uyo0Qr7JaLaDY1vQPxfQM98qGY1P9AwjtaloyfKH8fKR6TBh2-99vv9EVZyOtahrnW9eeizJp-c90SCvoX74UFU0UXsAU064G2arqA1Y1ACUTJ8LYoBGG44ILXyZUWtptlqv_zZ_S9gS-FrVhw4ls6Pglf-j8DzFJ9w4D6OqWdpvIbyGVqZwVMbuUYAvp1Z68Me_Fp70i1ZFo15ZZ2CLnSQAJwZ1CY41UGjvPlc3_SuFpybl9499HyGTS95-VbRduA6H0Xju3glnhKBF-S46d0gKnKW_dehFKMUOm5REWIVeeh8C2mMcqY670Gfe50idlOKcRjmp29QLQVRdfKCiiYsmBJrbUl_2CJ1NQF8q0_LBbaNHgBLP7FZ3xFQK6i62AQ5XdfcPsXxK3uTd5-BV2sbPF9oqKLlVVQ9K7T_ZRDklq3QPxM2HsBtlDbCcd3ic8fH9BQJ6mOykgclSr-v5_xD_vo4wBHR1hwPsykwTu3pKck0d0LGxTbk2QoTK4cDpIhWAC8SZ6wIsGQb9svY3ugU_85oLlJethjQs-JH5LNQe2Ubtk2ioHo1okR1IJcLZwTzQ6GdJnbkT4iFyl5tjpMhjlBU6n3Zkgf_zScM5vz3y9lQ16i_NUrTEB_50dP5Gb_M2GCcWxZBHSCHqB7htmBUITbnbocNdjbveOCRY3BKzaQT0FYWSRIcKX3TKwt-YqvFaQOtD0danlA56WMSCk1uxfezltfHMbAiJBVOY4J9B7qvCs_DgIjH0ZiAP4TXwwbV-GDbUILL8t_XxFdAItYoj3bjY9KvLPUktlAPrW64Ax4ZfIQSiDt4tAHuYp3snHikLDXc6GB9G45xFP7igoSnw9WXBScnJe5gqkUsT_j3eKv0npNK6v-qvqPweDQVNpbLhDmCvrV--7xghUIDnD7RV4wzxXsTownKK5BvMocoo6D4s8MTQY2VQwkAOxVkp9w1BOtOxJ4yyHDZGfKDA-oSlbKp0DYhOCwlgsXlxuBvYTsbLTvj7EtxeITfdahj6aKhc_Fx1dSayxIAfNMLtDiI4uDxN9VlexMQUnzys__eKxg4WSkDbJXXywrhzl1ez_iV8cOCygvafNPlfIIgFxUGdHJTGhC_DPcyGYGpml6vEP6_AMh4eNWVWaGGpoKML_g_uFi3fHUBLWHc9AuFTsCNFatpzJbVpsQutT166nMwvCOhf_-70-MsjDvpZ9AfG4soP-KSQIgSUOowZdMypN3hkSfXwW3Nwb6pw4ams4icUJWGuUKz_hvmPNbyAeJuAKA7mzl9F-K4ogrFh32uEi1f0hvE6GTxR7xcfVT2IxH3G_LkvcxNmTnRmAQAJC4i4RKy2xLGEfX5hOSMBwsjdsVNKtNMbCUZzE8sVVW-j9VezlfPkElboSfHVDMMBvEsy-6budwbOXQRPmLIIeZitfUlbfNTZUqUeQhTnkFBymbdHyDbBU6blcZDQHbS1pLWnj9ZDHf6Jbmptn3K8ljyUfqzsQ5vtpVSEps9gw_RQaZjTkQlQshCuMyHXrSpb9ft8vA85m-xwjyYLO_1luB)

---

# **Principes SOLID appliqués**

### **S — Single Responsibility Principle**

Chaque classe n’a **qu’une seule responsabilité** :

- `FireSpreadService` → gérer la propagation du feu
- `FireExtinguishService` → gestion de l’extinction
- `MovementService` → gestion des déplacements
- `Grid` → affichage
- `GameBoard` → moteur de simulation

### **O — Open/Closed Principle**

Les entités peuvent être **étendues sans modification**, exemple :

- ajouter un nouveau type d’obstacle
- ajouter un nouveau type de pompier
- ajouter un nouvel algorithme de propagation

### **L — Liskov Substitution Principle**

Toutes les entités héritent de `BoardElement`, donc interchangeables.

### **I — Interface Segregation**

Interfaces séparées :

- `DynamicElement`
- `StaticElement`
- `Board`
- `World`
- `Grid`

### **D — Dependency Inversion**

Exemple :

```java
Fire f = new Fire(new MovementService(), new FireSpreadService(...));
```

Les entités dépendant d’abstractions (services) et non de classes concrètes.

---

# **Patrons de conception utilisés**

### **Pattern VISITOR**

Utilisé pour déterminer si une case est traversable selon l’entité.
Permet d’étendre les règles sans modifier les entités.

### **Pattern STRATEGY**

- `FirePathFinder`
- `FireSpreadService`
- `MovementService`

Chaque service représente une stratégie interchangeable.

### **Pattern BUILDER + DIRECTOR**

Permet d’initialiser proprement la grille selon les paramètres utilisateur.

### **MVC (Model - View - Controller)**

- **Model** → simulation et logique interne
- **View** → `FirefighterGrid` + FXML
- **Controller** → interactions utilisateur

---

# **Fonctionnement de la simulation**

### Initialisation

Le `Director` utilise le `GameBuilder` pour créer :

- obstacles
- feux
- pompiers
- nuages

### Chaque tour (`updateToNextGeneration`)

- Les entités dynamiques calculent leur prochain état
- Le feu se propage selon les règles du spread service
- Les pompiers se déplacent vers le feu (BFS)
- Le camion fait 2 déplacements / tour
- Extinction des feux adjacents
- Mise à jour de la grille graphique

---

# **Compilation & Exécution**

Assurez-vous d’avoir :

- Java 21
- Gradle 8+
- JavaFX installé (ou via Gradle plugin)

### ✔ Lancer la simulation

```
./gradlew run
```

---

# **Ressources graphiques (pixel-art)**

Tous les sprites du projet ont été générés spécialement pour la simulation :

- empty (grass)
- fire
- cloud
- motorized firefighter
- firefighter
- rockery
- mountain
- road

---

# **Auteur**

**Akram Bouhraoua**
Projet universitaire — Licence Informatique
Programmation et Conception — Java/JavaFX
