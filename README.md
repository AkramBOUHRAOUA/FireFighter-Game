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

![Diagramme UML](docs/DiagrammeDeClass.jpg)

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
