#!/bin/sh
# Launcher placeholder: add the official Gradle 5.6.4 wrapper JAR to gradle/wrapper first.
DIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
if [ ! -f "$DIR/gradle/wrapper/gradle-wrapper.jar" ]; then
 echo 'Missing gradle/wrapper/gradle-wrapper.jar. Generate a wrapper with Gradle 5.6.4 or copy the official wrapper JAR from a trusted template.' >&2
 exit 1
fi
exec java -classpath "$DIR/gradle/wrapper/gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain "$@"
