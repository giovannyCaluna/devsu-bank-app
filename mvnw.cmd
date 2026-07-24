@REM ----------------------------------------------------------------------------
@REM Minimal Apache Maven Wrapper bootstrap for Windows.
@REM ----------------------------------------------------------------------------
@echo off
setlocal

set BASE_DIR=%~dp0
set WRAPPER_JAR=%BASE_DIR%.mvn\wrapper\maven-wrapper.jar
set WRAPPER_PROPERTIES=%BASE_DIR%.mvn\wrapper\maven-wrapper.properties

if defined JAVA_HOME (
  set JAVA_EXE=%JAVA_HOME%\bin\java.exe
) else (
  set JAVA_EXE=java
)

if not exist "%WRAPPER_JAR%" (
  for /f "tokens=1,* delims==" %%A in ('findstr /b wrapperUrl "%WRAPPER_PROPERTIES%"') do set WRAPPER_URL=%%B
  echo Downloading Maven Wrapper from: %WRAPPER_URL%
  powershell -Command "(New-Object System.Net.WebClient).DownloadFile('%WRAPPER_URL%','%WRAPPER_JAR%')"
)

"%JAVA_EXE%" -Dmaven.multiModuleProjectDirectory="%BASE_DIR%" -classpath "%WRAPPER_JAR%" org.apache.maven.wrapper.MavenWrapperMain %*
endlocal
