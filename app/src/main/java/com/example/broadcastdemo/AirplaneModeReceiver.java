package com.example.broadcastdemo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class AirplaneModeReceiver extends BroadcastReceiver {

    public interface OnAirplaneModeChangedListener {
        void onAirplaneModeChanged(boolean isEnabled);
    }

    private final OnAirplaneModeChangedListener listener;

    public AirplaneModeReceiver(OnAirplaneModeChangedListener listener) {
        this.listener = listener;
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_AIRPLANE_MODE_CHANGED.equals(intent.getAction())) {
            boolean isEnabled = intent.getBooleanExtra("state", false);
            String message = isEnabled ? "Airplane Mode is ON" : "Airplane Mode is OFF";

            // Show a Toast message to the mobile as requested
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show();

            if (listener != null) {
                listener.onAirplaneModeChanged(isEnabled);
            }
        }
    }
}
