package com.olivia.hwidspoofer;

import android.provider.Settings;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam;
import java.util.UUID;

public class XposedHook implements IXposedHookLoadPackage {
    @Override
    public void handleLoadPackage(final LoadPackageParam lpparam) throws Throwable {
        
        // Hedef uygulamanin paket adini buraya yaz
        if (lpparam.packageName.equals("com.sixtyseven.client")) {
            XposedBridge.log("HWID Spoofer: Hedef bulundu -> " + lpparam.packageName);

            // 1. ANDROID_ID Degistir
            XposedHelpers.findAndHookMethod(Settings.Secure.class, "getString",
                android.content.ContentResolver.class, String.class, new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                    if (param.args[1].equals(Settings.Secure.ANDROID_ID)) {
                        param.setResult(UUID.randomUUID().toString().replace("-", "").substring(0, 16));
                    }
                }
            });

            // 2. Cihaz Seri Numarasini Degistir
            XposedHelpers.findAndHookMethod(android.os.Build.class, "getSerial", new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                    param.setResult("SPOOFED" + (int)(Math.random() * 100000));
                }
            });
        }
    }
}
