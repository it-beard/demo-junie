#!/bin/sh
# Runs the app (or any Gradle tasks passed as arguments), locating a JDK if needed.
set -e
cd "$(dirname "$0")"

if [ -z "$JAVA_HOME" ] && ! java -version >/dev/null 2>&1; then
    for jdk in /opt/homebrew/opt/openjdk@21 /opt/homebrew/opt/openjdk /usr/local/opt/openjdk@21 /usr/local/opt/openjdk; do
        if [ -x "$jdk/bin/java" ]; then
            export JAVA_HOME="$jdk"
            break
        fi
    done
    if [ -z "$JAVA_HOME" ]; then
        echo "JDK not found. Install it with: brew install openjdk@21" >&2
        exit 1
    fi
fi

[ $# -eq 0 ] && set -- run
exec ./gradlew "$@"
