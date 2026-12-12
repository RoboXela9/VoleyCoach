package com.voleycoach.app

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.webkit.PermissionRequest
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private var web: WebView? = null
    private var requestedCameraInResume = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            val webView = WebView(this)
            web = webView
            setContentView(webView)

            webView.settings.apply {
                javaScriptEnabled = true
                domStorageEnabled = true
                allowFileAccess = true
                allowContentAccess = true
                mediaPlaybackRequiresUserGesture = false
                mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
            }

            webView.webViewClient = object : WebViewClient() {
                override fun onReceivedError(
                    view: WebView?,
                    request: WebResourceRequest?,
                    error: WebResourceError?
                ) {
                    if (request?.isForMainFrame == true) {
                        val desc = error?.description?.toString() ?: "Error al cargar index.html"
                        view?.loadData(
                            "<html><body style='font-family:sans-serif;padding:16px;'>" +
                                "<h3>Error en WebView</h3><p>$desc</p></body></html>",
                            "text/html",
                            "UTF-8"
                        )
                    }
                }
            }

            webView.webChromeClient = object : WebChromeClient() {
                override fun onPermissionRequest(request: PermissionRequest) {
                    runOnUiThread {
                        request.grant(request.resources)
                    }
                }
            }

            onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    val currentWeb = web
                    if (currentWeb != null && currentWeb.canGoBack()) {
                        currentWeb.goBack()
                    } else {
                        isEnabled = false
                        onBackPressedDispatcher.onBackPressed()
                    }
                }
            })

            webView.loadUrl("file:///android_asset/index.html")
        } catch (t: Throwable) {
            val errorView = TextView(this).apply {
                text = "Fallo al iniciar: ${t.javaClass.simpleName}\n${t.localizedMessage ?: t.message ?: ""}"
                setPadding(32, 64, 32, 32)
            }
            setContentView(errorView)
        }
    }

    override fun onResume() {
        super.onResume()
        try {
            if (!requestedCameraInResume &&
                ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED
            ) {
                requestedCameraInResume = true
                ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.CAMERA), 22)
            }
        } catch (_: Throwable) {
        }
    }

    override fun onDestroy() {
        web?.destroy()
        web = null
        super.onDestroy()
    }
}
