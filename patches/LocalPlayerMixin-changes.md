# LocalPlayerMixin — Flight Input Patch

## Overview

Reconstruction of the key changes introduced in the
locally tested flightfix.1 build, based on Java bytecode.

## 1. Injection Timing

The movement injection was relocated to execute after
the native input update.

```java
@Inject(
    method = "method_6007()V",
    at = @At(
        value = "INVOKE",
        target = "Lnet/minecraft/class_744;method_3129(ZF)V",
        shift = At.Shift.AFTER
    ),
    remap = false,
    require = 1
)
```

## 2. Mount State Management

Replaced boolean-based tracking with entity ID tracking.

```java
@Unique
private Integer cobblemon_controller$trackedMount;
```

When the controlled entity changes, the previous entity
is unmarked and the new entity is registered.

```java
if (!Objects.equals(
        currentMount,
        cobblemon_controller$trackedMount)) {

    if (cobblemon_controller$trackedMount != null) {
        OutOfFocusRidingTracker.unmarkAsControlled(
            cobblemon_controller$trackedMount
        );
    }

    if (currentMount != null) {
        OutOfFocusRidingTracker.markAsControlled(
            currentMount
        );
    }

    cobblemon_controller$trackedMount = currentMount;
}
```

## 3. Input Preservation

Existing movement input is preserved rather than
unconditionally overwritten.

```java
if (input.field_3905 != 0.0f
        || input.field_3907 != 0.0f) {
    return;
}
```

## 4. Analog Stick Processing

The modified implementation uses Math.hypot and
bounded radial normalization.

```java
float magnitude = (float) Math.hypot(forward, sideways);

if (magnitude <= 0.15f) {
    return;
}

float scale = Math.min(
    1.0f,
    (magnitude - 0.15f) / 0.85f
) / magnitude;

input.field_3905 = forward * scale;
input.field_3907 = sideways * scale;
```

## Validation Status

- Original and modified bytecode compared.
- Injection target verified.
- Movement logic verified through static analysis.
- Source recompilation pending.
- Regression testing pending.

## Scope

These excerpts document the implemented modifications.
They are not a standalone compilable class or a
redistribution of the complete original implementation.
