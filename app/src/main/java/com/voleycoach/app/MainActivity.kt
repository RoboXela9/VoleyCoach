package com.voleycoach.app
import android.Manifest
import android.app.Activity
import android.os.Bundle
import android.webkit.*
import android.content.pm.PackageManager
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : Activity() {
  private lateinit var web: WebView
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    web = WebView(this)
    web.settings.javaScriptEnabled = true
    web.settings.domStorageEnabled = true
    web.settings.mediaPlaybackRequiresUserGesture = false
    web.webChromeClient = object: WebChromeClient() {
      override fun onPermissionRequest(request: PermissionRequest) {
        runOnUiThread { request.grant(request.resources) }
      }
    }
    web.loadUrl("file:///android_asset/index.html")
    setContentView(web)
    if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED)
      ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.CAMERA), 22)
  }
  override fun onBackPressed() { if (web.canGoBack()) web.goBack() else super.onBackPressed() }
}