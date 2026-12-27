# JavaScript bridges are called by name from the WebView.
-keepclassmembers class * {
    @android.webkit.JavascriptInterface <methods>;
}
-keep class com.yannmalen546wq.malenapp.LocalDatabase { *; }
-keepattributes JavascriptInterface
