# AI Farmer Assistant - Windows setup helper
# Run this once from the project root before opening/syncing in Android Studio.

$ErrorActionPreference = 'Stop'
$sdk = Join-Path $env:LOCALAPPDATA 'Android\Sdk'

if (-not (Test-Path $sdk)) {
    Write-Host "Android SDK was not found at: $sdk" -ForegroundColor Yellow
    Write-Host "Install Android SDK from Android Studio > SDK Manager, then run this script again." -ForegroundColor Yellow
    exit 1
}

$sdkEscaped = $sdk.Replace('\','\\')
$lines = @("sdk.dir=$sdkEscaped")

$key = Read-Host "Enter Gemini API key (leave blank to use local model only)"
if ($key -and $key.Trim().Length -gt 0) {
    $lines += "GEMINI_API_KEY=$($key.Trim())"
}

$localProperties = Join-Path (Get-Location) 'local.properties'
$lines | Set-Content -Path $localProperties -Encoding ASCII

Write-Host "Created local.properties" -ForegroundColor Green
Write-Host "SDK: $sdk" -ForegroundColor Green
if ($key -and $key.Trim().Length -gt 0) {
    Write-Host "Gemini Vision: configured" -ForegroundColor Green
} else {
    Write-Host "Gemini Vision: not configured (local PlantVillage fallback will be used)" -ForegroundColor Yellow
}
Write-Host "Now open this folder in Android Studio and Sync Project with Gradle Files." -ForegroundColor Cyan
