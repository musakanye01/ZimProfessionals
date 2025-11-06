# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
-keepattributes SourceFile,LineNumberTable


# If you keep the line number information, uncomment this to
# hide the original source file name.
-renamesourcefileattribute SourceFile

-keepattributes Signature


# Gson specific classes
-dontwarn sun.misc.**
#-keep class com.google.gson.stream.** { *; }

# Application classes that will be serialized/deserialized over Gson
-keep class com.google.gson.examples.android.model.** { <fields>; }

-keepclassmembers class com.app.zimprofessionals.model.Applicant {
 !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.ApplicantResponse {
  !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.Apply {
   !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.ApplyResponse {
    !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.AuthResponse {
 !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.Candidate {
     !transient <fields>;}

 -keepclassmembers class com.app.zimprofessionals.model.CandidateResponse {
         !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.Company {
 !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.CompanyProfile {
 !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.AddJob {
  !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.Like {
  !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.Unlike {
 !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.UpdateJob {
 !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.DeleteJob {
 !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.Job {
 !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.JobResponse {
 !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.Profession {
 !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.Skill {
 !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.User {
 !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.ErrorResponse {
 !transient <fields>;}

 -keepclassmembers class com.app.zimprofessionals.model.ValidationError {
  !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.Profile {
 !transient <fields>;}

 -keepclassmembers class com.app.zimprofessionals.model.Comment {
  !transient <fields>;}

   -keepclassmembers class com.app.zimprofessionals.model.DeleteAccount {
    !transient <fields>;}

-keepclassmembers class com.app.zimprofessionals.model.ProfilePicture {
 !transient <fields>;}

 -keepattributes SourceFile,LineNumberTable        # Keep file names and line numbers.
 -keep public class * extends java.lang.Exception

# Prevent proguard from stripping interface information from TypeAdapter, TypeAdapterFactory,
# JsonSerializer, JsonDeserializer instances (so they can be used in @JsonAdapter)
-keep class * extends com.google.gson.TypeAdapter
-keep class * implements com.google.gson.TypeAdapterFactory
-keep class * implements com.google.gson.JsonSerializer
-keep class * implements com.google.gson.JsonDeserializer

# Retain generic signatures of TypeToken and its subclasses with R8 version 3.0 and higher.
-keep,allowobfuscation,allowshrinking class com.google.gson.reflect.TypeToken
-keep,allowobfuscation,allowshrinking class * extends com.google.gson.reflect.TypeToken
