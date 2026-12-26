# Java Railway Simulation

A Java railway simulation coursework project developed using the Leeds Beckett OOP Railway Simulation library.

## Project structure

```text
Railway-Simulation/
├── README.md
└── src/
    └── assignment/
        ├── MainClass.java
        ├── MyRailway.java
        ├── NewLoco.java
        └── SlowLocomotive.java
```

## Current features in the submitted source

- Starts the railway simulation through `MainClass`.
- Extends the supplied `OOPrailwaySim` framework.
- Supports the commands `about`, `start`, `stop`, and `reset`.
- Creates standard, slow, and identified locomotives.
- Attaches a carriage to a selected locomotive.
- Changes a locomotive's animation speed.
- Checks command names and handles invalid numeric input.
- Uses inheritance and method overriding for the locomotive classes.

## Dependency

The source imports classes from:

`uk.ac.leedsbeckett.oop.*`

The university-provided OOP Railway Simulation JAR is required to compile and run this project. It is not included in this repository because it is an external course dependency. Add the supplied JAR to the project's classpath in your IDE before running `assignment.MainClass`.

## Commands

| Command | Purpose |
|---|---|
| `about` | Displays project information |
| `start` | Starts the simulation |
| `stop` | Stops the simulation |
| `reset` | Resets the simulation state |
| `addloco [x] [y]` | Adds a standard locomotive (default position: 4, 3) |
| `addslowloco x y` | Adds a slow locomotive |
| `addnewloco x y` | Adds an identified locomotive |
| `attachcarriage [id]` | Attaches a carriage to a locomotive |
| `detachcarriage [id]` | Runs the current detach-command handling |
| `speed id value` | Sets a locomotive's animation step |

## Notes

This repository contains the Java source supplied for the project. The current `detachcarriage` command validates the locomotive ID and displays a message, but the supplied implementation does not yet call a library method to detach a carriage. The maximum-locomotive check is currently applied in the `addloco` command; the other locomotive-creation commands do not apply that same check.

The project has not been compiled or run as part of this upload because the external university JAR was not supplied.
