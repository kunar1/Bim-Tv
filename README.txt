Barbados Live Stream Android Project

What this is:
- A clean standalone Android app project.
- It does not copy the uploaded FLIX VISION app code or branding.
- The only selectable option is: Barbados Live Stream.
- The stream plays CBC TV8 Barbados using HLS/M3U8 in AndroidX Media3 ExoPlayer.

Stream URL currently used:
https://1740288887.rsc.cdn77.org/1740288887/index.m3u8

Build in Android Studio:
1. Open the BarbadosLiveStream folder.
2. Let Gradle sync.
3. Build > Build APK(s).
4. Install the generated APK on your Android device.

To replace the stream later:
Open app/src/main/java/com/droidtech/barbadoslive/MainActivity.java
Change BARBADOS_STREAM_URL.
