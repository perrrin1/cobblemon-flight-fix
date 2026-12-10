# Mixin Registration and Build Metadata

## Mixin Configuration

File: cobblemon_controller_support.mixins.json

The new flight focus mixin was appended to the
client-side mixin registration list.

```diff
- "client.SidedRidingStateMixin"
+ "client.SidedRidingStateMixin",
+ "client.FlightMouseFocusMixin"
```

This registration allows the Mixin framework to load
the new flight input handling implementation.

## Build Metadata

File: fabric.mod.json

```diff
- "version": "1.1.5"
+ "version": "1.1.5+flightfix.1"
```

The modified version identifies the experimental
flight fix independently from the original release.

## Compatibility

- Minecraft 1.21.1
- Java 21 or higher
- Fabric Loader 0.17.2 or higher
- MixinExtras 0.4.1

## Attribution

Original mod: Cobblemon Controller Support
Original authors: Raguto & Yemagh

Original licensing and author metadata remain unchanged.

This document contains only the configuration changes
introduced in the experimental flight fix.
