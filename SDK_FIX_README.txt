AI FARMER ASSISTANT - SDK LOCATION FIX

This ZIP includes local.properties configured for the Windows account:
Arindam Sahoo

Configured SDK:
C:\Users\Arindam Sahoo\AppData\Local\Android\Sdk

If Android Studio is installed under a different Windows account or the SDK is in another location:
1. Double-click FIX_SDK_LOCATION.bat.
2. It automatically uses %LOCALAPPDATA%\Android\Sdk.
3. Re-open/sync the project in Android Studio.

If that folder does not exist, open Android Studio > Tools > SDK Manager and install the Android SDK.

IMPORTANT:
The Android SDK itself cannot be packaged inside this project ZIP. It is installed separately by Android Studio.
