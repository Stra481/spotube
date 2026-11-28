@echo off
cd /d C:\dev\spotube
call gradlew.bat :composeApp:run --no-parallel --max-workers=1 -Pkotlin.compiler.execution.strategy=in-process
