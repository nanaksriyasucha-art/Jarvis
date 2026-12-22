package com.sucha.jarvis;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {

    WebView jarvis;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        jarvis = new WebView(this);
        jarvis.setWebViewClient(new WebViewClient());

        jarvis.getSettings().setJavaScriptEnabled(true);

        setContentView(jarvis);

        jarvis.loadUrl(
            "https://nanaksriyasucha-art.github.io/Jarvis/"
        );
    }
}
