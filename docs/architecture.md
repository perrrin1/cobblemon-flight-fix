# Solution Architecture

## Overview

The flight fix modifies two client-side input processing
components while preserving the original mod structure.

The solution addresses window focus restrictions,
movement injection timing and mount state management.

## Component Architecture

```mermaid
flowchart TD
    A[Controller Input] --> B[ControllerManager]
    B --> C[LocalPlayerMixin]
    B --> D[FlightMouseFocusMixin]
    E[ControllerConfig] --> C
    E --> D
    F[FlyingController] --> C
    F --> D
    C --> G[Player Movement Input]
    C --> H[OutOfFocusRidingTracker]
    D --> I[Mouse Focus Processing]
    G --> J[Flight Mechanics]
    I --> J
```

## Input Processing Flow

```mermaid
flowchart TD
    A[Native Input Update] --> B[Movement Injection]
    B --> C{Out-of-focus flight eligible?}
    C --> D[Update Mount Tracking]
    D --> E{Eligible?}
    E -->|No| F[Preserve Native Behavior]
    E -->|Yes| G{Existing Movement Input?}
    G -->|Yes| F
    G -->|No| H[Read Analog Stick]
    H --> I{Magnitude above 0.15?}
    I -->|No| F
    I -->|Yes| J[Normalize Analog Input]
    J --> K[Update Movement and Direction Flags]
```

## Architectural Decisions

### Conditional Focus Override

The window focus check is overridden only when
out-of-focus controller input is enabled, a controller
is connected, no screen is open and the player is
riding a flying Pokemon.

### Input Lifecycle

Movement injection occurs after the native input
update to reduce input overwrite conflicts.

### Entity State Tracking

Entity identifiers replace boolean mount tracking,
allowing previously tracked entities to be unmarked
when the active mount changes.

### Radial Deadzone

A 15 percent radial deadzone filters small analog
stick movements. Input magnitude is normalized
and bounded.

## Design Principles

- Separation of responsibilities
- Conditional runtime behavior
- Input preservation
- Explicit state management
- Minimal intervention scope

## Technical Limitations

The architecture is based on static analysis of the
original and modified JAR files.

Source recompilation and systematic regression
testing remain pending.

## Attribution

Original mod: Cobblemon Controller Support
Original authors: Raguto & Yemagh

Independent flight fix investigation: Gabriel Perrin.
