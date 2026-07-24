#!/bin/sh
# ----------------------------------------------------------------------------
# Minimal Apache Maven Wrapper bootstrap.
#
# Ensures .mvn/wrapper/maven-wrapper.jar is present (downloading it from the
# wrapperUrl declared in maven-wrapper.properties when missing) and then hands
# control to it. Distribution download/version selection is handled by the jar
# using the distributionUrl from the same properties file.
# ----------------------------------------------------------------------------
set -e

BASE_DIR=$(cd "$(dirname "$0")" && pwd)
WRAPPER_DIR="$BASE_DIR/.mvn/wrapper"
WRAPPER_JAR="$WRAPPER_DIR/maven-wrapper.jar"
WRAPPER_PROPERTIES="$WRAPPER_DIR/maven-wrapper.properties"

if [ -z "$JAVA_HOME" ]; then
  JAVA_EXE=$(command -v java || true)
else
  JAVA_EXE="$JAVA_HOME/bin/java"
fi
if [ -z "$JAVA_EXE" ]; then
  echo "Error: JAVA_HOME is not set and 'java' was not found on the PATH." >&2
  exit 1
fi

if [ ! -f "$WRAPPER_JAR" ]; then
  WRAPPER_URL=$(grep '^wrapperUrl' "$WRAPPER_PROPERTIES" | cut -d= -f2-)
  echo "Downloading Maven Wrapper from: $WRAPPER_URL"
  if command -v curl >/dev/null 2>&1; then
    curl -fsSL -o "$WRAPPER_JAR" "$WRAPPER_URL"
  elif command -v wget >/dev/null 2>&1; then
    wget -q -O "$WRAPPER_JAR" "$WRAPPER_URL"
  else
    echo "Error: neither curl nor wget is available to download the wrapper." >&2
    exit 1
  fi
fi

exec "$JAVA_EXE" \
  -Dmaven.multiModuleProjectDirectory="$BASE_DIR" \
  -classpath "$WRAPPER_JAR" \
  org.apache.maven.wrapper.MavenWrapperMain "$@"
