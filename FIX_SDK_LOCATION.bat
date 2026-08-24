@echo off
setlocal
set "SDK=%LOCALAPPDATA%\Android\Sdk"
if not exist "%SDK%" (
  echo Android SDK was not found at:
  echo %SDK%
  echo.
  echo Open Android Studio ^> SDK Manager and install the Android SDK.
  pause
  exit /b 1
)
>local.properties echo sdk.dir=%SDK:\=/%
echo.
echo SDK location configured:
echo %SDK%
echo.
echo You can now open this folder in Android Studio.
pause
