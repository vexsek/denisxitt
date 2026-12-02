webView.settings.javaScriptEnabled = true
webView.setBackgroundColor(android.graphics.Color.TRANSPARENT)
webView.addJavascriptInterface(DenisxitBridge(this), "DenisxitNative")
webView.loadUrl("file:///android_asset/index.html")
