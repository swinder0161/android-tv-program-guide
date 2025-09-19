package com.egeniq.androidtvprogramguide.util;

import android.os.Handler;
import android.os.Looper;

public class Utils {
    public static void runOnMainThread(final Runnable runnable) {
        final Object mutex = new Object();
        if(Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            new Handler(Looper.getMainLooper()).post(() -> {
                runnable.run();
                synchronized (mutex) {
                    mutex.notify();
                }
            });
            try {
                synchronized (mutex) {
                    mutex.wait();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
