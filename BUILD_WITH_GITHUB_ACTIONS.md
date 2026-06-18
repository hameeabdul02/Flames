# Building APK with GitHub Actions

This repository uses GitHub Actions to automatically build APK files.

## Automated Workflows

### 1. **Build APK** (`.github/workflows/build-apk.yml`)
Automatically triggered on:
- Push to `main` or `develop` branches
- Pull requests to `main`

**What it does:**
- Sets up Java 17 environment
- Runs `./gradlew assembleDebug` to build debug APK
- Uploads APK as workflow artifact (7-day retention)
- Uploads build reports

**Download APK:**
1. Go to your GitHub Actions runs
2. Click on the completed workflow
3. Scroll to "Artifacts" section
4. Download `app-debug` APK

### 2. **Release APK** (`.github/workflows/release-apk.yml`)
Manually triggered via workflow dispatch or when you create a git tag

**What it does:**
- Builds release APK
- Creates GitHub Release with APK attached
- 30-day artifact retention

**To trigger:**
```bash
# Option 1: Create a version tag
git tag v1.0.0
git push origin v1.0.0

# Option 2: Manually trigger in GitHub Actions UI
# Go to Actions → Release APK → Run workflow
```

## Viewing Builds

### GitHub Actions Dashboard
1. Go to your repository: https://github.com/hameeabdul02/Flames
2. Click **Actions** tab
3. View all workflow runs
4. Click on a run to see details
5. Download artifacts from the run

### Build Logs
Each workflow displays:
- Gradle build output
- Compilation errors (if any)
- APK output location
- Build reports (lint results, etc.)

## APK Files Generated

- **Debug APK**: `app-debug.apk` (~5-10 MB)
  - Used for testing on emulator/device
  - Can be installed directly
  
- **Release APK**: `app-release-unsigned.apk` (~5-8 MB)
  - For distribution (needs signing for production)
  - Created on version tags

## Installing the APK

### On Android Device/Emulator
```bash
# Download APK first, then:
adb install path/to/app-debug.apk

# Or for release build:
adb install path/to/app-release-unsigned.apk
```

### Manual Install
1. Download APK from workflow artifacts
2. Transfer to Android device
3. Open file manager on device
4. Tap APK file to install
5. Grant permissions when prompted

## Troubleshooting

### Build Fails
1. Check **Actions** tab for error logs
2. Common issues:
   - Java version mismatch (needs Java 17)
   - Missing gradle wrapper
   - Dependency conflicts

### APK Not Appearing
- Wait for workflow to complete (usually 2-5 minutes)
- Check if job succeeded (green checkmark)
- Refresh the artifacts section

### Size Issues
- Debug APK is normal ~5-10 MB
- Release APK without signing is ~5-8 MB
- After signing with keystore, size may increase slightly

## Next Steps

### For Production Release
To sign APK for distribution:
1. Generate signing keystore:
```bash
keytool -genkey -v -keystore release-key.jks \
  -keyalg RSA -keysize 2048 -validity 10000 \
  -alias release-key
```

2. Add to GitHub Secrets:
   - Go to Settings → Secrets and variables → Actions
   - Add `RELEASE_KEYSTORE_BASE64` (base64 encoded jks file)
   - Add `RELEASE_KEY_PASSWORD`
   - Add `RELEASE_KEY_ALIAS`

3. Update workflow to sign APK

### Continuous Deployment
You can extend the workflow to:
- Automatically upload to Google Play Store
- Send notifications to Slack/Discord
- Generate changelogs
- Run automated tests

## Resources

- [GitHub Actions Documentation](https://docs.github.com/en/actions)
- [Android Gradle Build Guide](https://developer.android.com/build)
- [Gradle Wrapper](https://docs.gradle.org/current/userguide/gradle_wrapper.html)
