package com.chesspamp.app

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var web: WebView
    private lateinit var panel: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = android.widget.FrameLayout(this)
        web = WebView(this).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.loadsImagesAutomatically = true
            webViewClient = WebViewClient()
            webChromeClient = WebChromeClient()
            loadUrl("https://www.chess.com/")
        }
        root.addView(web, android.widget.FrameLayout.LayoutParams(-1, -1))

        panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 14, 18, 14)
            setBackgroundColor(Color.rgb(28, 32, 40))
            elevation = 12f
        }
        val heading = TextView(this).apply {
            text = "ChessPamp"
            textSize = 18f
            setTextColor(Color.WHITE)
        }
        val info = TextView(this).apply {
            text = "Навчальний режим • Аналіз партій"
            textSize = 12f
            setTextColor(Color.LTGRAY)
            setPadding(0, 5, 0, 10)
        }
        val note = TextView(this).apply {
            text = "Відкрий аналіз завершеної партії на Chess.com. Ця початкова версія відкриває сайт і показує панель; розпізнавання дошки та стрілки ще не підключені."
            textSize = 13f
            setTextColor(Color.WHITE)
        }
        val hide = Button(this).apply {
            text = "Згорнути панель"
            setOnClickListener { panel.visibility = View.GONE; Toast.makeText(this@MainActivity, "Панель згорнута", Toast.LENGTH_SHORT).show() }
        }
        val show = Button(this).apply {
            text = "Показати ChessPamp"
            setOnClickListener { panel.visibility = View.VISIBLE }
        }
        panel.addView(heading)
        panel.addView(info)
        panel.addView(note)
        panel.addView(hide)
        val p = android.widget.FrameLayout.LayoutParams(-1, android.widget.FrameLayout.LayoutParams.WRAP_CONTENT, Gravity.TOP)
        p.setMargins(14, 42, 14, 0)
        root.addView(panel, p)
        val sp = android.widget.FrameLayout.LayoutParams(-2, -2, Gravity.BOTTOM or Gravity.END)
        sp.setMargins(0, 0, 16, 20)
        root.addView(show, sp)
        setContentView(root)
    }

    @Deprecated("Deprecated in Android")
    override fun onBackPressed() {
        if (::web.isInitialized && web.canGoBack()) web.goBack() else super.onBackPressed()
    }

    override fun onDestroy() {
        if (::web.isInitialized) web.destroy()
        super.onDestroy()
    }
}
