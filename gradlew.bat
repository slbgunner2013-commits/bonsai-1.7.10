@echo off
set DIR=%~dp0
if not exist "%DIR%gradle\wrapper\gradle-wrapper.jar" (
 echo Missing gradle\wrapper\gradle-wrapper.jar. Generate a wrapper with Gradle 5.6.4 or copy the official wrapper JAR from a trusted template.
 exit /b 1
)
java -classpath "%DIR%gradle\wrapper\gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain %*
