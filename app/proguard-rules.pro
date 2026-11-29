# Room Database Keep Rules
-keep class * extends androidx.room.RoomDatabase { *; }
-keep class com.project.visprapp.data.local.** { *; }
-dontwarn androidx.room.paging.**

# Kotlin Stdlib & Coroutines
-keep class kotlin.collections.** { *; }
-keep class kotlinx.coroutines.** { *; }

# AndroidX Startup & Lifecycle
-keep class androidx.startup.** { *; }
-keep class androidx.lifecycle.** { *; }
