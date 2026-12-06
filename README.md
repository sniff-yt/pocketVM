# PocketVM

PocketVM is a lightweight Linux-inspired desktop simulation mod for Fabric on Minecraft 1.16.3. It is **not** a real virtual machine and does not boot Windows/Linux ISOs or execute a Linux kernel.

## Target
- Minecraft Java 1.16.3
- Fabric Loader 0.11.3+
- Fabric API 0.25.0+build.415-1.16
- Java 8 bytecode target; build with Java 21 + Gradle 8.5
- Android/Zalith is a target environment, not yet device-tested

## Build on Android (Termux)
1. Extract this project in Termux-accessible storage or `$HOME`.
2. Run:
   ```sh
   bash build-pocketvm.sh
   ```
3. The output JAR will be at `output/pocketvm-0.1.0.jar`.

The script installs Termux packages only if needed and downloads Gradle 8.5 into this project folder. It requires an internet connection for Gradle and Maven dependencies.

## Install
Copy `output/pocketvm-0.1.0.jar` into the `mods` folder of a Minecraft 1.16.3 Fabric instance that also has a matching Fabric API installed.

## Current prototype
- Adds a computer block.
- Right-clicking the block opens a KDE-inspired simulated desktop.
- Includes placeholder Files, Terminal, Notes and Settings screens.
- No real OS virtualization, persistent virtual disk, or full interactive shell yet.
