#!/data/data/com.termux/files/usr/bin/bash
set -euo pipefail

# PocketVM Android/Termux builder for Minecraft 1.16.3 + Fabric.
# Requires Termux with internet access and Java 21.

ROOT="$(cd "$(dirname "$0")" && pwd)"
cd "$ROOT"

if ! command -v pkg >/dev/null 2>&1; then
  echo "ERROR: Run this script inside Termux on Android."
  exit 1
fi

if ! command -v java >/dev/null 2>&1; then
  echo "Installing Java..."
  pkg update -y
  pkg install -y openjdk-21 wget unzip
fi

if ! command -v wget >/dev/null 2>&1 || ! command -v unzip >/dev/null 2>&1; then
  pkg install -y wget unzip
fi

JAVA_VERSION="$(java -version 2>&1 | head -n 1)"
echo "Using $JAVA_VERSION"

GRADLE_VERSION="8.5"
TOOLS="$ROOT/.build-tools"
GRADLE_HOME="$TOOLS/gradle-$GRADLE_VERSION"
mkdir -p "$TOOLS"

if [ ! -x "$GRADLE_HOME/bin/gradle" ]; then
  ARCHIVE="$TOOLS/gradle-$GRADLE_VERSION-bin.zip"
  echo "Downloading Gradle $GRADLE_VERSION..."
  wget -q --show-progress "https://services.gradle.org/distributions/gradle-$GRADLE_VERSION-bin.zip" -O "$ARCHIVE"
  unzip -q -o "$ARCHIVE" -d "$TOOLS"
  rm -f "$ARCHIVE"
fi

export JAVA_HOME="$(dirname "$(dirname "$(readlink -f "$(command -v java)")")")"
export PATH="$JAVA_HOME/bin:$GRADLE_HOME/bin:$PATH"

echo "Building PocketVM..."
gradle --no-daemon clean build

JAR="$ROOT/build/libs/pocketvm-0.1.0.jar"
if [ ! -f "$JAR" ]; then
  echo "ERROR: Build finished but expected JAR was not found. Check build/libs/."
  ls -la "$ROOT/build/libs" || true
  exit 1
fi

mkdir -p "$ROOT/output"
cp "$JAR" "$ROOT/output/pocketvm-0.1.0.jar"
echo
echo "SUCCESS: $ROOT/output/pocketvm-0.1.0.jar"
echo "Copy that JAR into your Zalith instance's mods folder."
