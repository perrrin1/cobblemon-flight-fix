# Technical Analysis

## 1. Investigation Scope

This investigation focuses on controller-based flight
input becoming unresponsive when the Minecraft window
loses focus.

## 2. Technical Environment

| Component | Version |
|---|---|
| Minecraft | 1.21.1 |
| Java | 21 |
| Fabric Loader | >= 0.17.2 |
| MixinExtras | 0.4.1 |
| Original Mod | 1.1.5 |
| Modified Build | 1.1.5+flightfix.1 |

## 3. Investigation Methodology

The original and modified JAR files were analyzed using:

- Archive integrity verification
- Binary file comparison
- Java bytecode disassembly using javap
- Method and field inspection
- Mixin annotation analysis
- SHA-256 integrity hashing

## 4. Binary Comparison

| Metric | Original | Modified |
|---|---:|---:|
| Archive entries | 102 | 103 |
| Java classes | 78 | 79 |
| LocalPlayerMixin size | 7114 B | 3086 B |
| Added entries | - | 1 |
| Modified entries | - | 3 |
| Removed entries | - | 0 |

All other existing archive entries remained unchanged.

### Modified Components

- LocalPlayerMixin.class
- cobblemon_controller_support.mixins.json
- fabric.mod.json

### Added Component

- FlightMouseFocusMixin.class

## 5. Potential Root Causes

Static analysis identified several potential contributors
to the reported behavior:

- Reflection-based movement field access.
- Early movement injection in the update lifecycle.
- Window focus restrictions during mouse processing.
- Boolean-based mount state tracking.

These findings represent technical hypotheses supported
by bytecode analysis, rather than independently isolated
root causes.

## 6. Implemented Solution

### Movement Processing

Replaced reflective movement field access with direct
input field manipulation.

The injection was relocated to execute after the native
input update.

Existing non-zero movement input is preserved.

### Window Focus Handling

Introduced FlightMouseFocusMixin using MixinExtras.

The focus override is restricted to scenarios where:

- Out-of-focus input is enabled.
- A controller is connected.
- No GUI screen is open.
- The player is riding a flying Pokemon.

### Mount State Management

Replaced boolean-based tracking with entity ID tracking.

Previously controlled entities are unmarked when the
active mount changes or becomes ineligible.

### Analog Input Normalization

- Preserved the existing 15% radial deadzone.
- Replaced magnitude calculation with Math.hypot.
- Bounded normalized input magnitude.
- Updated directional movement flags.

## 7. Artifact Integrity

SHA-256 fingerprints of the analyzed archives:

### Original Build

```text
6d648a2226a206fdecea3ec7e65a361f209d10a6c57256843e7c139a23e00818
```

### Modified Build

```text
0542247e406709f50e07b6269c1785ecea9e4e92c7b3a06150fad2d7ddf3c545
```

Both archives passed integrity verification.

## 8. Validation Status

- [x] Archive integrity verification
- [x] Binary comparison
- [x] Bytecode inspection
- [x] Preliminary local gameplay validation
- [ ] Source recompilation
- [ ] Formal regression testing
- [ ] Multiplayer compatibility validation
- [ ] Original developer review

## 9. Technical Limitations

The published Java excerpts were reconstructed from
compiled bytecode.

The reconstructed source has not yet been recompiled
or independently validated as a complete build.

Preliminary gameplay success was reported by the
investigator.

## 10. Attribution

Original mod: Cobblemon Controller Support

Original developers: Raguto & Yemagh

Independent technical investigation: Gabriel Perrin

Original license: All Rights Reserved.

No original or modified JAR binaries are distributed
through this repository.
