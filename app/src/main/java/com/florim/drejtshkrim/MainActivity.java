package com.florim.drejtshkrim;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import androidx.webkit.WebViewAssetLoader;
public class MainActivity extends Activity {
 WebView web; PermissionRequest pending; ValueCallback<Uri[]> chooser;
 final String origin="https://appassets.androidplatform.net";
 @Override public void onCreate(Bundle b){super.onCreate(b);web=new WebView(this);setContentView(web);
 WebViewAssetLoader loader=new WebViewAssetLoader.Builder().addPathHandler("/assets/",new WebViewAssetLoader.AssetsPathHandler(this)).build();
 web.getSettings().setJavaScriptEnabled(true);web.getSettings().setDomStorageEnabled(true);web.getSettings().setAllowFileAccess(false);web.getSettings().setAllowContentAccess(true);web.getSettings().setMediaPlaybackRequiresUserGesture(false);
 web.setWebViewClient(new WebViewClient(){@Override public WebResourceResponse shouldInterceptRequest(WebView v,WebResourceRequest r){return loader.shouldInterceptRequest(r.getUrl());}
 @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return !("https".equals(r.getUrl().getScheme()) && "appassets.androidplatform.net".equals(r.getUrl().getHost()));}});
 web.setWebChromeClient(new WebChromeClient(){
 @Override public void onPermissionRequest(PermissionRequest r){runOnUiThread(()->{if(!origin.equals(r.getOrigin().toString().replaceAll("/$",""))){r.deny();return;} if(checkSelfPermission(android.Manifest.permission.CAMERA)==PackageManager.PERMISSION_GRANTED){r.grant(new String[]{PermissionRequest.RESOURCE_VIDEO_CAPTURE});}else{pending=r;requestPermissions(new String[]{android.Manifest.permission.CAMERA},10);}});}
 @Override public void onPermissionRequestCanceled(PermissionRequest r){if(pending==r)pending=null;}
 @Override public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> cb,FileChooserParams p){if(chooser!=null)chooser.onReceiveValue(null);chooser=cb;try{startActivityForResult(p.createIntent(),11);}catch(Exception e){chooser.onReceiveValue(null);chooser=null;}return true;}
 });web.loadUrl(origin+"/assets/index.html");}
 @Override public void onRequestPermissionsResult(int r,String[] p,int[] g){super.onRequestPermissionsResult(r,p,g);if(r==10&&pending!=null){if(g.length>0&&g[0]==PackageManager.PERMISSION_GRANTED)pending.grant(new String[]{PermissionRequest.RESOURCE_VIDEO_CAPTURE});else pending.deny();pending=null;}}
 @Override protected void onActivityResult(int r,int s,Intent d){super.onActivityResult(r,s,d);if(r==11&&chooser!=null){chooser.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(s,d));chooser=null;}}
}
