@echo off
setlocal
cd /d "%~dp0"
set "WRAPPER=%~dp0gradle\wrapper\gradle-wrapper.jar"
if not exist "%WRAPPER%" (
    echo Downloading the official Gradle wrapper on first run...
    powershell.exe -NoProfile -Command "$ErrorActionPreference='Stop'; $p=Join-Path (Get-Location) 'gradle\wrapper\gradle-wrapper.jar'; Invoke-WebRequest -UseBasicParsing -Uri 'https://raw.githubusercontent.com/gradle/gradle/v8.14.3/gradle/wrapper/gradle-wrapper.jar' -OutFile ($p+'.tmp'); Move-Item -Force ($p+'.tmp') $p"
    if errorlevel 1 exit /b 1
)
set "JAVA_EXE=java.exe"
if defined JAVA_HOME set "JAVA_EXE=%JAVA_HOME%\bin\java.exe"
"%JAVA_EXE%" -classpath "%WRAPPER%" org.gradle.wrapper.GradleWrapperMain %*
exit /b %ERRORLEVEL%
