package com.bayansmart.app;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.net.Uri;
import java.io.InputStream;
import java.io.IOException;
public class MainActivity extends Activity {
 private WebView web;
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  web=new WebView(this);
  web.getSettings().setJavaScriptEnabled(true);
  web.getSettings().setDomStorageEnabled(true);
  web.getSettings().setAllowFileAccess(false);
  web.getSettings().setAllowContentAccess(false);
  web.setWebViewClient(new WebViewClient(){
   @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest req){return true;}
   @Override public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest req){
    Uri u=req.getUrl(); if(!"https".equals(u.getScheme())||!"bayan.local".equals(u.getHost()))return new WebResourceResponse("text/plain","UTF-8",null);
    String p=u.getPath(); if(p==null)return null;
    String name=p.equals("/")?"index.html":p.substring(1);
    String mime;
    switch(name){case "index.html":mime="text/html";break;case "app.js":case "engine.js":case "sw.js":mime="application/javascript";break;case "manifest.webmanifest":mime="application/manifest+json";break;case "icon.svg":mime="image/svg+xml";break;default:return new WebResourceResponse("text/plain","UTF-8",null);}
    try{InputStream stream=getAssets().open(name);return new WebResourceResponse(mime,"UTF-8",stream);}catch(IOException e){return new WebResourceResponse("text/plain","UTF-8",null);}
   }
  });
  setContentView(web);web.loadUrl("https://bayan.local/index.html");
 }
 @Override protected void onDestroy(){if(web!=null){web.destroy();}super.onDestroy();}
}
