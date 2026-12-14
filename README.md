# FireFighter

A fire-fighting simulation in Java and JavaFX. Fires spread across a pixel-art grid, firefighters and fire trucks go out to put them out, clouds drift around and help, and roads, mountains and rocks get in the way.

It was the main project of the programming and software design course in my third year at Aix-Marseille University. The course gave us a small starting version; the point of the project was to redesign it properly: a clean architecture, design patterns where they actually help, and code that's easy to extend. The class diagram is in `docs/DiagrammeDeClass.jpg` and the full report (in French) in `docs/firefighter_rapport.pdf`.

## What it does

Each turn, every moving element works out its next state. Fire spreads to its neighbours, firefighters walk towards the nearest fire using a breadth-first search, trucks move two cells per turn, and anything next to a firefighter, a truck or a cloud gets put out. Then the grid is redrawn.

In the window you can play, pause, restart or go step by step, and choose how many fires, firefighters, trucks, clouds, mountains, roads and rocks to start with.

## How it's built

```
model/
  elements/          everything on the board: fire, firefighters, trucks, clouds, obstacles
  services/          the rules: fire spreading, putting fires out, movement, path finding
  Visitor/           which elements can cross which cells
  initialization/    builds the board from the chosen settings
  world/             GameBoard, the simulation itself
view/                the grid on screen
controller/          the buttons and settings
util/Position.java   an immutable position
```

A few choices worth explaining:

- Whether an element can walk onto a cell (can a truck cross a mountain? can fire spread onto a road?) is decided with the Visitor pattern, so adding a new obstacle doesn't mean editing every element.
- Fire spreading, extinguishing and movement are separate services passed into the elements, so a different spreading rule can be swapped in without touching `Fire`.
- The board is built by a `Director` driving a `GameBuilder`, which keeps the setup code out of the simulation.
- The whole thing follows MVC: the model doesn't know about JavaFX at all.

## Running it

You need Java 21. Gradle and JavaFX are downloaded on the first run.

```bash
./gradlew run
```

The sprites (grass, fire, cloud, firefighter, truck, rocks, mountain, road) were made for this project.
