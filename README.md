# Inkball Game

A Java implementation of the **Inkball** puzzle game, developed using the **Processing** graphics library and **Gradle**.

The objective of the game is to guide coloured balls into holes of the corresponding colour by drawing lines on the game board. Balls interact with walls, player-drawn lines, holes, and other game elements through collision detection and vector-based physics.

## Features

- Interactive 2D game built with Java and Processing
- Object-oriented game architecture
- Level layouts loaded from text files
- JSON-based game configuration
- Multiple ball, wall, and hole colours
- Ball spawning system with configurable spawn intervals
- Vector-based collision detection and reflection
- Player-drawn lines for redirecting balls
- Hole attraction and ball capture mechanics
- Dynamic scoring system
- Level timer and progression
- Pause and restart functionality
- Sprite-based graphics and game assets
- Gradle-based build and dependency management
- JUnit testing support

## Gameplay

Balls spawn from designated spawners and move around the game board with an initial random trajectory.

The player can draw lines using the mouse to redirect balls toward holes. When a ball collides with a player-drawn line, its velocity is reflected according to the normal vector of the line segment and the line is removed.

Balls are attracted toward nearby holes. Successfully capturing a ball in a compatible hole increases the score, while capturing a ball in an incompatible hole decreases the score and returns the ball to the spawn queue.

The level is completed when all balls have been successfully captured.

## Controls

| Control | Action |
|---|---|
| Left mouse button | Draw a line |
| Right mouse button | Remove a drawn line |
| Spacebar | Pause / resume the game |
| `R` | Restart the current level or restart the game |

## Technologies

- Java
- Processing
- Gradle
- JSON
- JUnit

## Project Structure

```text
src/
├── main/
│   ├── java/inkball/
│   │   ├── App.java
│   │   ├── Ball.java
│   │   ├── GameElement.java
│   │   ├── Hole.java
│   │   ├── Level.java
│   │   ├── Line.java
│   │   ├── Score.java
│   │   ├── Timer.java
│   │   └── Wall.java
│   └── resources/inkball/
│       └── game sprites
└── test/
    └── java/inkball/
        └── SampleTest.java
```

Game settings are stored in `config.json`, while level layouts are defined using text files such as `level1.txt`.

## Running the Game

Make sure Java is installed, then run the project using the included Gradle wrapper:

### macOS / Linux

```bash
./gradlew run
```

### Windows

```bash
gradlew.bat run
```

## Build

To compile and test the project:

```bash
./gradlew build
```

## About

This project was developed as part of **INFO1113 – Object-Oriented Programming** at the University of Sydney.

It demonstrates practical application of object-oriented programming, interactive graphics, collision detection, vector mathematics, file-based configuration, and game state management in Java.
