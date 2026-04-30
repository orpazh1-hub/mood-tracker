# Keep Room generated classes
-keep class * extends androidx.room.RoomDatabase { *; }
-keep @androidx.room.Entity class * { *; }
-keep class androidx.room.** { *; }

# AdMob (Play Services Ads)
-keep class com.google.android.gms.ads.** { *; }
