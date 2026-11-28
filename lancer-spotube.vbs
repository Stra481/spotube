Set sh = CreateObject("WScript.Shell")
sh.Run "cmd /c C:\dev\spotube\lancer-spotube.bat > C:\dev\spotube\lancement.log 2>&1", 0, False
