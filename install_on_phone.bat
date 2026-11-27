@echo off
echo =======================================================
echo   TunisGuide -- Install APK to Physical Phone
echo =======================================================
echo.
echo 1. Connect your Android phone with a USB cable.
echo 2. Make sure 'Developer Options' and 'USB Debugging' are enabled on your phone.
echo.
pause
echo.
echo Detecting connected devices...
adb devices
echo.
echo Installing TunisGuide.apk...
adb -d install -r "%~dp0TunisGuide.apk"
if %ERRORLEVEL% EQU 0 (
    echo.
    echo [SUCCESS] TunisGuide installed successfully on your phone!
) else (
    echo.
    echo [NOTE] If installation failed:
    echo - Make sure your phone screen is UNLOCKED.
    echo - Accept the "Allow USB Debugging" prompt on your phone screen.
    echo - Or simply transfer TunisGuide.apk via WhatsApp, Telegram, or USB cable.
)
echo.
pause
