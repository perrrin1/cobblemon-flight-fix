# Cobblemon Flight Fix

![Java](https://img.shields.io/badge/Java-21-orange)
![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-green)
![Fabric](https://img.shields.io/badge/Mod_Loader-Fabric-blue)
![Status](https://img.shields.io/badge/Status-Experimental-yellow)

An independent technical investigation and experimental
fix for controller-based flight mechanics in Cobblemon.

## Overview

This project addresses controller input issues affecting
flying Pokemon mounts when the Minecraft window loses focus.

The investigation involved Java bytecode analysis,
runtime input processing, Mixin injection and
entity state management.

## Problem

Controller-based flight input could become unresponsive
under certain window focus conditions.

The experimental fix modifies the input processing
lifecycle while preserving native behavior outside
the targeted scenario.

## Implemented Changes

- Conditional window focus handling.
- Movement injection after native input updates.
- Entity ID-based mount tracking.
- Preservation of existing movement input.
- Radial analog stick deadzone.
- Bounded input normalization.

## Technical Stack

| Technology | Purpose |
|---|---|
| Java 21 | Core implementation |
| Fabric | Mod loading |
| SpongePowered Mixin | Runtime code injection |
| MixinExtras | Expression modification |
| Controlify | Controller integration |
| Cobblemon | Game mechanics |

## Documentation

| Document | Description |
|---|---|
| [Technical Analysis](docs/technical-analysis.md) | Bytecode investigation |
| [Solution Architecture](docs/architecture.md) | Component and processing diagrams |
| [Testing](docs/testing.md) | Validation and regression strategy |
| [Flight Focus Mixin](patches/FlightMouseFocusMixin.java) | Reconstructed Java implementation |
| [Movement Changes](patches/LocalPlayerMixin-changes.md) | Movement and state management changes |
| [Mixin Registration](patches/mixin-registration.md) | Configuration and versioning |

## Engineering Workflow

1. Problem identification
2. Binary and bytecode analysis
3. Input lifecycle investigation
4. Experimental implementation
5. Preliminary gameplay validation
6. Technical documentation
7. Regression testing

## Project Status

- [x] Problem investigation
- [x] Experimental binary modification
- [x] Preliminary local gameplay testing
- [x] Bytecode comparison
- [x] Technical documentation
- [x] Architecture documentation
- [ ] Source recompilation
- [ ] Formal regression testing
- [ ] Upstream contribution

## Disclaimer

This repository documents an independent technical
investigation and experimental modification.

The published source excerpts were reconstructed
from the locally tested modified bytecode and
are not a standalone build.

No original proprietary JAR files are distributed.

This project is not officially affiliated with
Cobblemon, Controlify or Cobblemon Controller Support.

## Credits

Original mod: Cobblemon Controller Support

Original developers: Raguto & Yemagh

- [Original project](https://modrinth.com/mod/cobblemon-controller-support)
- [Controlify](https://github.com/isXander/Controlify)

## Author

**Gabriel Perrin**

IT & Software Development

Interested in software architecture, game development,
reverse engineering and technical problem solving.

[GitHub Profile](https://github.com/perrrin1)
