package com.zin.nuwaapp.ui.screens

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.webkit.ProfileStore
import androidx.webkit.WebViewCompat
import androidx.webkit.WebViewFeature
import com.zin.nuwaapp.ui.theme.HolderBackground
import com.zin.nuwaapp.ui.theme.HolderCard
import com.zin.nuwaapp.ui.theme.HolderCardAlt
import com.zin.nuwaapp.ui.theme.HolderGradient
import com.zin.nuwaapp.ui.theme.HolderPurple
import com.zin.nuwaapp.ui.theme.HolderText
import com.zin.nuwaapp.ui.theme.HolderTextMuted
import com.zin.nuwaapp.viewmodel.MuseAccount

private const val MUSE_URL = "https://muse.ai"

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun AgentWebScreen(
    account: MuseAccount,
    onBack: () -> Unit
) {
    var webView by remember { mutableStateOf<WebView?>(null) }
    var progress by remember { mutableIntStateOf(0) }
    var isLoading by remember { mutableStateOf(true) }

    BackHandler {
        val view = webView
        if (view != null && view.canGoBack()) {
            view.goBack()
        } else {
            onBack()
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            webView?.destroy()
            webView = null
        }
    }

    Column(modifier = Modifier.fillMaxSize().background(HolderBackground)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onBack,
                colors = ButtonDefaults.buttonColors(containerColor = HolderCard),
                shape = RoundedCornerShape(12.dp)
            ) { Text("← Kembali", color = HolderText, fontSize = 13.sp) }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    account.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp,
                    color = HolderText
                )
                Text(
                    account.role,
                    color = HolderTextMuted,
                    fontSize = 12.sp
                )
            }
            Button(
                onClick = { webView?.reload() },
                colors = ButtonDefaults.buttonColors(containerColor = HolderCardAlt),
                shape = RoundedCornerShape(12.dp)
            ) { Text("Muat Ulang", color = HolderText, fontSize = 13.sp) }
            Button(
                onClick = { webView?.loadUrl(MUSE_URL) },
                colors = ButtonDefaults.buttonColors(containerColor = HolderPurple),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.background(HolderGradient, RoundedCornerShape(12.dp))
            ) { Text("Buka muse.ai", color = Color.White, fontSize = 13.sp) }
        }

        Text(
            "Login sekali pakai akun Muse untuk agent ini. Kata sandi diketik " +
                "langsung di halaman muse.ai, tidak disimpan aplikasi.",
            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
            color = HolderTextMuted,
            fontSize = 12.sp
        )
        Spacer(Modifier.height(8.dp))

        if (isLoading) {
            LinearProgressIndicator(
                progress = { progress / 100f },
                modifier = Modifier.fillMaxWidth(),
                color = HolderPurple,
                trackColor = HolderCard
            )
        }

        AndroidView(
            modifier = Modifier.fillMaxWidth().weight(1f),
            factory = { context ->
                WebView(context).apply {
                    val profileName = "agent_" + account.id
                    try {
                        if (WebViewFeature.isFeatureSupported(WebViewFeature.MULTI_PROFILE)) {
                            ProfileStore.getInstance()
                                .getOrCreateProfile(profileName)
                            WebViewCompat.setProfile(this, profileName)
                        }
                    } catch (e: Exception) {
                    }

                    settings.apply {
                        javaScriptEnabled = true
                        domStorageEnabled = true
                        @Suppress("DEPRECATION")
                        databaseEnabled = true
                        loadWithOverviewMode = true
                        useWideViewPort = true
                        setSupportMultipleWindows(false)
                        javaScriptCanOpenWindowsAutomatically = true
                        mediaPlaybackRequiresUserGesture = false
                        userAgentString = (userAgentString ?: "") +
                            " Chrome/120.0.0.0 Mobile Safari/537.36"
                    }

                    webViewClient = object : WebViewClient() {
                        override fun onPageStarted(
                            view: WebView?,
                            url: String?,
                            favicon: Bitmap?
                        ) {
                            isLoading = true
                        }

                        override fun onPageFinished(view: WebView?, url: String?) {
                            isLoading = false
                            progress = 100
                        }
                    }
                    webChromeClient = object : WebChromeClient() {
                        override fun onProgressChanged(view: WebView?, newProgress: Int) {
                            progress = newProgress
                            isLoading = newProgress < 100
                        }
                    }

                    webView = this
                    loadUrl(MUSE_URL)
                }
            },
            update = { view ->
                webView = view
            }
        )
    }
}
