// SPDX-License-Identifier: GPL-3.0-only
package dev.mgu.standalone;
import android.app.*;
import android.content.Intent;
import android.graphics.Bitmap;
import android.view.*;
import android.widget.*;
import java.io.*;
import java.lang.reflect.Field;
final class EncodingChecks {
 static View settings(View v) { if("App settings".contentEquals(v.getContentDescription()==null?"":v.getContentDescription())) return v; if(v instanceof ViewGroup) { ViewGroup g=(ViewGroup)v;for(int i=0;i<g.getChildCount();i++){View found=settings(g.getChildAt(i));if(found!=null)return found;} }return null; }
 static void run(Instrumentation t) throws Exception {
  File dir=new File(t.getTargetContext().getExternalFilesDir(null),"encoding-previews");dir.mkdirs();
  for(String theme:new String[]{"light","dark"}) {
   AppSettings.prefs(t.getTargetContext()).edit().putString("theme",theme).putString("transport","ethernet").commit();
   MainActivity a=(MainActivity)t.startActivitySync(new Intent(t.getTargetContext(),MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));t.waitForIdleSync();Thread.sleep(1400);
   Field f=MainActivity.class.getDeclaredField("connectionLabel");f.setAccessible(true);TextView status=(TextView)f.get(a);
   if(!status.getText().toString().equals("\u25cf  No adapter") && !status.getText().toString().equals("\u25cf  IP setup needed") && !status.getText().toString().equals("\u25cf  Address ready"))throw new AssertionError("Unexpected no-adapter text: "+status.getText());
   View gear=settings(a.getWindow().getDecorView());if(!(gear instanceof FrameLayout)||((FrameLayout)gear).getChildCount()!=1)throw new AssertionError("Drawn settings icon missing");
   t.runOnMainSync(()->{try{View v=a.getWindow().getDecorView();Bitmap b=Bitmap.createBitmap(v.getWidth(),v.getHeight(),Bitmap.Config.ARGB_8888);v.draw(new android.graphics.Canvas(b));try(OutputStream out=new FileOutputStream(new File(dir,theme+".png"))){b.compress(Bitmap.CompressFormat.PNG,100,out);}b.recycle();}catch(IOException e){throw new RuntimeException(e);}});
   Instrumentation.ActivityMonitor monitor=t.addMonitor(SettingsActivity.class.getName(),null,false);t.runOnMainSync(()->gear.performClick());Activity opened=t.waitForMonitorWithTimeout(monitor,5000);if(opened==null)throw new AssertionError("Settings did not open");t.removeMonitor(monitor);t.runOnMainSync(()->{opened.finish();a.finish();});t.waitForIdleSync();
  }
  AppSettings.prefs(t.getTargetContext()).edit().putString("theme","auto").commit();
 }
}
