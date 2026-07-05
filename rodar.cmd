@echo off
setlocal

set "JAVAFX_LIB=javafx-sdk\lib"

if not exist "%JAVAFX_LIB%" (
    set "JAVAFX_LIB=C:\javafx-sdk\lib"
)

if not exist "%JAVAFX_LIB%" (
    echo JavaFX nao encontrado.
    echo Coloque a pasta javafx-sdk dentro deste projeto ou em C:\javafx-sdk
    pause
    exit /b 1
)

if not exist build mkdir build

javac --module-path "%JAVAFX_LIB%" --add-modules javafx.controls -encoding UTF-8 -d build *.java
if errorlevel 1 (
    echo Erro ao compilar.
    pause
    exit /b 1
)

java --module-path "%JAVAFX_LIB%" --add-modules javafx.controls -cp build MainApp
