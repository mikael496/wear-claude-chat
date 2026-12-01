package com.mikael.clauderemoto

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.wear.remote.interactions.RemoteActivityHelper
import java.util.concurrent.Executors

// Abre el chat del proyecto FIVEERR de claude.ai en el reloj (WebView con tu sesión).
// Si el reloj no tiene WebView, ofrece abrirlo en el celular emparejado.
class MainActivity : Activity() {
    private val PROJECT = "https://claude.ai/code/project/chan_01X4p4MwB6eQy2eiLzc2S3nR"
    private var web: WebView? = null

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        web = try { WebView(this) } catch (e: Throwable) { null }
        val w = web ?: return showFallback("Este reloj no tiene navegador interno.")
        CookieManager.getInstance().setAcceptCookie(true)
        CookieManager.getInstance().setAcceptThirdPartyCookies(w, true)
        w.settings.apply {
            javaScriptEnabled = true; domStorageEnabled = true; databaseEnabled = true
            useWideViewPort = true; loadWithOverviewMode = true
            setSupportZoom(true); builtInZoomControls = true; displayZoomControls = false
            textZoom = 85
            userAgentString = "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0 Mobile Safari/537.36"
        }
        w.webViewClient = object : WebViewClient() {
            override fun onPageFinished(v: WebView, url: String) { CookieManager.getInstance().flush() }
        }
        w.webChromeClient = WebChromeClient()
        w.setBackgroundColor(Color.BLACK)
        w.setOnLongClickListener { openOnPhone(); true } // mantener presionado = abrir en el celular
        setContentView(w)
        if (b != null) w.restoreState(b) else w.loadUrl(PROJECT)
    }

    private fun showFallback(msg: String) {
        val t = TextView(this).apply { text = "$msg\nÁbrelo en el celular:"; setTextColor(Color.WHITE); gravity = Gravity.CENTER; setPadding(24, 40, 24, 12) }
        val btn = Button(this).apply { text = "Abrir chat en el celular"; setOnClickListener { openOnPhone() } }
        setContentView(LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER; addView(t); addView(btn) })
    }

    private fun openOnPhone() {
        val i = Intent(Intent.ACTION_VIEW, Uri.parse(PROJECT)).addCategory(Intent.CATEGORY_BROWSABLE)
        RemoteActivityHelper(this, Executors.newSingleThreadExecutor()).startRemoteActivity(i)
        Toast.makeText(this, "Abriendo en el celular…", Toast.LENGTH_SHORT).show()
    }

    override fun onSaveInstanceState(o: Bundle) { super.onSaveInstanceState(o); web?.saveState(o) }
    @Deprecated("Deprecated in Java")
    override fun onBackPressed() { val w = web; if (w != null && w.canGoBack()) w.goBack() else super.onBackPressed() }
}
