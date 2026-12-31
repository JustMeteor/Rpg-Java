@echo off
chcp 65001 > nul
title CRPG_Java
cls

reg add HKCU\Console /v VirtualTerminalLevel /t REG_DWORD /d 1 /f > nul

if not exist out mkdir out
javac -encoding UTF-8 -d out -sourcepath src src\main\Main.java
java -Dfile.encoding=UTF-8 -cp out main.Main

pause

