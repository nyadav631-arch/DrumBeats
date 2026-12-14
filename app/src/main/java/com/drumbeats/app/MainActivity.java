package com.drumbeats.app;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.graphics.Color;
public class MainActivity extends Activity {
  @Override public void onCreate(Bundle state) {
    super.onCreate(state);
    getWindow().setStatusBarColor(Color.rgb(10,10,10));
    getWindow().setNavigationBarColor(Color.rgb(10,10,10));
    WebView view = new WebView(this);
    view.setBackgroundColor(Color.rgb(10,10,10));
    view.getSettings().setJavaScriptEnabled(true);
    view.getSettings().setDomStorageEnabled(true);
    view.setWebViewClient(new WebViewClient());
    setContentView(view);
    view.loadUrl("https://nyadav631-arch.github.io/DrumBeats/");
  }
}