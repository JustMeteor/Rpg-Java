@echo off
setlocal
cd /d "%~dp0"
chcp 65001 > nul
title CRPG_Java

reg add HKCU\Console /v VirtualTerminalLevel /t REG_DWORD /d 1 /f > nul

where javac > nul 2>&1
if errorlevel 1 (
    echo JDK not found. Install JDK and add javac to PATH.
    pause
    exit /b 1
)

if not exist src (
    echo Folder src not found: %CD%\src
    pause
    exit /b 1
)

if not exist out mkdir out

set "SOURCES=%TEMP%\Rpg-Java-sources-%RANDOM%.txt"
> "%SOURCES%" echo.
for /r "%~dp0src" %%F in (*.java) do >> "%SOURCES%" echo "%%~fF"

echo Compiling...
javac -encoding UTF-8 -d "%~dp0out" @"%SOURCES%"
if errorlevel 1 (
    del "%SOURCES%" > nul 2>&1
    echo.
    echo Compilation failed.
    pause
    exit /b 1
)
del "%SOURCES%" > nul 2>&1

java -Dfile.encoding=UTF-8 -cp "%~dp0out" main.Main
set "EXITCODE=%ERRORLEVEL%"

echo.
pause
exit /b %EXITCODE%
