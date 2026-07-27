# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in /Users/maheswararr/Library/Android/sdk/tools/proguard/proguard-android.txt
# You can edit the include path and order by changing the proguardFiles
# directive in build.gradle.kts.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# Keep Kotlin-specific attributes
-keepattributes *Annotation*,Signature,InnerClasses,EnclosingMethod,SourceFile,LineNumberTable

# Prevent warning spam from AndroidX libraries
-dontwarn androidx.compose.**
-dontwarn androidx.lifecycle.**
-dontwarn androidx.core.**
-dontwarn com.bumptech.glide.**
