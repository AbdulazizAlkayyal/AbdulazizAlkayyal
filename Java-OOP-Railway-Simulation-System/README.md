# Java Object-Oriented Railway Simulation System

A Java railway simulation coursework project developed using the Leeds Beckett OOP Railway Simulation library.

## Project structure

```text
Java-OOP-Railway-Simulation-System/
├── MainClass.java
├── MyRailway.java
├── NewLoco.java
├── SlowLocomotive.java
└── README.md
```

The Java source files use the `assignment` package.

## Overview

The project extends the supplied `OOPrailwaySim` framework and adds command-based control for a railway simulation. It includes:

- A main class to launch the simulation.
- A controller class that processes simulation commands.
- Standard, slow and identified locomotive classes.
- Locomotive creation and tracking.
- Carriage attachment through the simulation framework.
- Locomotive speed adjustment.
- Input validation and exception handling.
- An `onTick()` method that reports tracked locomotives.

## Commands

| Command | Purpose |
|---|---|
| `about` | Displays project information. |
| `start` | Starts the simulation. |
| `stop` | Stops the simulation. |
| `addloco [x] [y]` | Adds a standard locomotive; defaults to position (4, 3) when coordinates are omitted. |
| `addslowloco x y` | Adds a slow locomotive. |
| `addnewloco x y` | Adds a locomotive with an ID. |
| `attachcarriage [id]` | Attaches a carriage to the selected locomotive; defaults to locomotive ID 1. |
| `detachcarriage [id]` | Checks the locomotive ID and displays a confirmation message. |
| `speed id value` | Sets the animation step for a locomotive. |
| `reset` | Stops the simulation and resets the tracked locomotive count. |

## Requirements

- Java Development Kit (JDK).
- The Leeds Beckett `uk.ac.leedsbeckett.oop` Railway Simulation library supplied for the coursework (including its required dependencies).

The university library JAR is not included in this repository. Add the supplied JAR to the project classpath in your IDE before compiling and running the application.

## Notes

This folder contains the code I wrote for the project. The railway library was supplied by the university. The `detachcarriage` command currently validates the locomotive ID and displays a message; it does not implement carriage removal. I ran and tested the program during the coursework, using the supplied university library.
