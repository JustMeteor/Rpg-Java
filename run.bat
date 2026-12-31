@echo off
chcp 65001 > nul
title CRPG_Java
cls

reg add HKCU\Console /v VirtualTerminalLevel /t REG_DWORD /d 1 /f > nul

java -Dfile.encoding=UTF-8 -cp "out\production\Rpg Java" main.Main

pause
