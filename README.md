# ContactList
Dummy React Native App - Just another contact list.


Based on [video course](https://www.youtube.com/watch?v=npe3Wf4tpSg&list=WL&index=18&t=31326s).

Uses this [app](https://truly-contacts.herokuapp.com/) as a backend.

## App structure

The app uses React Native 0.89.1 and React 19.3 in JavaScript. Paths below are relative to `contacts/`.

- `App.js` mounts the global state provider and the root navigator.
- `src/navigations/` checks AsyncStorage for a saved user and opens either the login stack or the drawer. The drawer contains the contact list, details, editor and settings.
- `src/screens/` connects the forms and lists in `src/components/` to actions and reducers in `src/context/`.
- `src/helpers/axiosIntstance.js` sends REST requests with the saved token. `src/helpers/uploadImage.js` uploads photos to Firebase Storage. The contact record stores the download URL.

## Build and run

Use Node 24 and run the following from `contacts/`. Create a local `.env` with `DEV_BACKEND_URI` and `PROD_BACKEND_URI` pointing to the existing REST API base URLs. The login screen can render without an API.

```sh
npm ci
npm test -- --runInBand
npm start
```

Keep Metro running in this terminal. It serves the JavaScript bundle on port 8081. The app opens on the emulator, simulator or connected device. Run the platform commands below in a second terminal from `contacts/`.

### Android on macOS

Install Android Studio and use its SDK Manager to install Android SDK Platform 37, Build-Tools 37.0.0, Platform-Tools, Android Emulator and NDK 28.2.13676358.

For the default macOS installation, run these commands in the second terminal. They select Android Studio’s bundled JDK 25 for this shell only.

```sh
export ANDROID_HOME="$HOME/Library/Android/sdk"
export JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home"
export PATH="$JAVA_HOME/bin:$ANDROID_HOME/platform-tools:$ANDROID_HOME/emulator:$PATH"
java -version
```

Create and start a virtual device in Android Studio’s Device Manager or connect an Android device with USB debugging enabled. Once `adb devices` shows the device as `device`, run the app.

```sh
adb devices
npm run android
```

The debug build passed with Android Studio’s bundled JDK 25 and Temurin 17. If Gradle fails at `JdkImageTransform` with GraalVM 25.0.2’s `jlink`, switch to one of these JDKs in the terminal running `npm run android`.

### iOS

For iOS, install Xcode and Bundler. Add your Firebase `GoogleService-Info.plist` to the contacts target for photo uploads. Then run the following from `contacts/`.

```sh
bundle install
(cd ios && bundle exec pod install)
npm run ios
```

## Known issues

- Logout doesn't redirect to login screen if the app was moved to the background before


## To implement

- Call buttons do nothing,
- Some functionality in settings is missing.

