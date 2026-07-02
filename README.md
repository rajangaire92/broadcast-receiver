# BroadcastReceiver Demo (Java, Android)

A minimal Android Studio project showing two ways `BroadcastReceiver` is used:

1. **Custom broadcast** — `CustomBroadcastReceiver` catches a broadcast that
   the app sends itself when you tap a button.
2. **System broadcast** — `BatteryReceiver` catches Android's built-in
   `ACTION_BATTERY_CHANGED` broadcast and shows live battery %.

Both receivers are **registered dynamically in code** (`registerReceiver` /
`unregisterReceiver` in `MainActivity`), since:
- Battery broadcasts can only be received this way (can't be declared in the Manifest).
- It's the simplest, most reliable way to demo the concept.

## How to open this in Android Studio

**Option A — Open directly (recommended)**
1. Unzip this project.
2. In Android Studio: `File > Open...` and select the unzipped `BroadcastDemo` folder.
3. Let Gradle sync (it will download the Gradle wrapper/AGP automatically the
   first time — make sure you're online).
4. Run the app on an emulator or device.

**Option B — Paste into a fresh project**
If Option A gives you Gradle sync issues (e.g. due to network/proxy), just:
1. Create a new project in Android Studio: `Empty Views Activity`, Language = **Java**,
   Package name = `com.example.broadcastdemo`.
2. Replace the generated `MainActivity.java` and `activity_main.xml` with the
   ones from this project.
3. Add the two new files `CustomBroadcastReceiver.java` and
   `BatteryReceiver.java` into the same package.
4. Run it.

## What to try
- Tap **"Send Custom Broadcast"** → a Toast appears and the text updates —
  that's `CustomBroadcastReceiver.onReceive()` firing.
- Watch the **Battery Level** text — unplug/plug your device or change the
  battery level in the emulator's Extended Controls (Battery tab) to see it
  update live.

## Key concepts this demonstrates
- Creating a class that extends `BroadcastReceiver` and overriding `onReceive()`.
- Sending your own broadcast with `sendBroadcast(intent)`.
- Listening to a system-wide "sticky" broadcast (`ACTION_BATTERY_CHANGED`).
- Registering/unregistering receivers in `onStart()`/`onStop()` (context-registered,
  a.k.a. "dynamic" receivers) to avoid leaks.
- Handling the Android 13+ requirement to specify `RECEIVER_NOT_EXPORTED` /
  `RECEIVER_EXPORTED` when registering receivers in code.
