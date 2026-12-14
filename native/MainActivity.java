package com.gba.pink;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;

import com.getcapacitor.BridgeActivity;
import com.getcapacitor.BridgeWebViewClient;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends BridgeActivity {

  @Override
  public void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);

    WebView web = getBridge().getWebView();
    web.getSettings().setMediaPlaybackRequiresUserGesture(false);

    // The mGBA WebAssembly core uses threads, which need SharedArrayBuffer.
    // That requires cross-origin isolation, so every local response gets these headers.
    getBridge().setWebViewClient(new BridgeWebViewClient(getBridge()) {
      @Override
      public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
        WebResourceResponse res = super.shouldInterceptRequest(view, request);
        if (res != null) {
          Map<String, String> headers = new HashMap<>();
          if (res.getResponseHeaders() != null) headers.putAll(res.getResponseHeaders());
          headers.put("Cross-Origin-Opener-Policy", "same-origin");
          headers.put("Cross-Origin-Embedder-Policy", "require-corp");
          headers.put("Cross-Origin-Resource-Policy", "same-origin");
          res.setResponseHeaders(headers);
        }
        return res;
      }
    });

    // Reload so the first page load also goes through the client above.
    String url = web.getUrl();
    web.loadUrl(url != null ? url : "https://localhost/");

    hideSystemBars();
  }

  @Override
  public void onWindowFocusChanged(boolean hasFocus) {
    super.onWindowFocusChanged(hasFocus);
    if (hasFocus) hideSystemBars();
  }

  private void hideSystemBars() {
    getWindow().getDecorView().setSystemUiVisibility(
        View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
            | View.SYSTEM_UI_FLAG_FULLSCREEN
            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
            | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
            | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
            | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);
  }
}
