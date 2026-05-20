@echo off
setlocal
REM Simple Poker Game - JavaFX SDK Run Script

set "FX_LIB="

if not "%PATH_TO_FX%"=="" (
    if exist "%PATH_TO_FX%\javafx.controls.jar" set "FX_LIB=%PATH_TO_FX%"
)

if "%FX_LIB%"=="" if not "%JAVAFX_HOME%"=="" (
    if exist "%JAVAFX_HOME%\lib\javafx.controls.jar" set "FX_LIB=%JAVAFX_HOME%\lib"
    if exist "%JAVAFX_HOME%\javafx.controls.jar" set "FX_LIB=%JAVAFX_HOME%"
)

if "%FX_LIB%"=="" (
    for %%D in ("%PATH:;=" "%") do (
        if exist "%%~D\javafx.controls.jar" set "FX_LIB=%%~D"
        if exist "%%~D\lib\javafx.controls.jar" set "FX_LIB=%%~D\lib"
        if exist "%%~D\..\lib\javafx.controls.jar" set "FX_LIB=%%~fD\..\lib"
    )
)

if "%FX_LIB%"=="" (
    for /d %%D in ("%~dp0javafx-sdk-*") do (
        if exist "%%~D\lib\javafx.controls.jar" set "FX_LIB=%%~D\lib"
    )
)

if "%FX_LIB%"=="" (
    for /d %%D in ("C:\javafx-sdk-*") do (
        if exist "%%~D\lib\javafx.controls.jar" set "FX_LIB=%%~D\lib"
    )
)

if "%FX_LIB%"=="" (
    echo ERROR: JavaFX SDK lib folder was not found.
    echo.
    echo Put JavaFX in a folder like C:\javafx-sdk-26.0.1, or set one of these:
    echo    set PATH_TO_FX=C:\javafx-sdk-26.0.1\lib
    echo    set JAVAFX_HOME=C:\javafx-sdk-26.0.1
    echo.
    pause
    exit /b 1
)

echo Using JavaFX from: %FX_LIB%
echo.
echo Compiling...
javac --module-path "%FX_LIB%" --add-modules javafx.controls *.java

if %ERRORLEVEL% neq 0 (
    echo.
    echo Compilation failed!
    pause
    exit /b 1
)

echo.
echo Running Poker Game...
java --enable-native-access=javafx.graphics --module-path "%FX_LIB%" --add-modules javafx.controls PokerGame

pause
