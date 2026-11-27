@echo off
echo =======================================================
echo   TunisGuide -- Pull SQLite Database from Emulator
echo =======================================================
echo.
adb exec-out run-as com.tunisguide cat databases/tunisguide.db > "%~dp0tunisguide.db"
if %ERRORLEVEL% EQU 0 (
    echo [SUCCESS] Database pulled to tunisguide.db!
    echo.
    echo Open 'tunisguide.db' in the IDE file explorer to view with SQLite Viewer.
) else (
    echo [ERROR] Failed to pull database.
    echo Ensure the emulator is running and TunisGuide is installed.
)
echo.
pause
