package com.example.broadcastdemo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.BatteryManager;

/**
 * Demonstrates listening to a SYSTEM broadcast: Intent.ACTION_BATTERY_CHANGED.
 * This is a "sticky" broadcast the OS sends automatically, so we don't need
 * to send anything ourselves — just register this receiver.
 */
public class BatteryReceiver extends BroadcastReceiver {

    public interface OnBatteryChangedListener {
        void onBatteryChanged(int percentage);
    }

    private final OnBatteryChangedListener listener;

    public BatteryReceiver(OnBatteryChangedListener listener) {
        this.listener = listener;
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        int level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
        int scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, -1);

        if (level != -1 && scale != -1 && listener != null) {
            int batteryPct = Math.round((level / (float) scale) * 100);
            listener.onBatteryChanged(batteryPct);
        }
    }
}
