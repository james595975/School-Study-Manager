package com.android.schoolstudymanager // 본인의 패키지명에 맞게 두세요

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.addCallback // 뒤로가기 기능을 위해 필요
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val myWebView: WebView = findViewById(R.id.webView)

        // ⚙️ 웹뷰 설정 블록
        myWebView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true

            // 팩맨처럼 이 공간 안에 아래 두 줄을 추가하는 것입니다!
            useWideViewPort = true       // 👈 추가! (화면 비율 맞춤)
            loadWithOverviewMode = true  // 👈 추가! (화면 크기 축소/확대)
        }

        myWebView.webViewClient = WebViewClient()
        myWebView.loadUrl("https://gunpohs-study.vercel.app") // 본인이 원하는 주소
    }

    // 뒤로가기 버튼 처리 (선택 사항이지만 권장)
    override fun onStart() {
        super.onStart()
        val myWebView: WebView = findViewById(R.id.webView)
        onBackPressedDispatcher.addCallback(this) {
            if (myWebView.canGoBack()) {
                myWebView.goBack()
            } else {
                finish()
            }
        }
    }
}