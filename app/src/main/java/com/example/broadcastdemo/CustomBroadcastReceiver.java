package com.example.broadcastdemo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

/**
 * A simple custom BroadcastReceiver.
 * It is registered dynamically (in code) inside MainActivity and listens
 * for a custom action that we broadcast ourselves when the button is clicked.
 */
public class CustomBroadcastReceiver extends BroadcastReceiver {

    // Callback so the Activity can react to the broadcast (update UI, etc.)
    public interface OnMessageReceivedListener {
        void onMessageReceived(String message);
    }

    private final OnMessageReceivedListener listener;

    public CustomBroadcastReceiver(OnMessageReceivedListener listener) {
        this.listener = listener;
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        String message = intent.getStringExtra("message");

        // Show that the receiver actually fired
        Toast.makeText(context, "Broadcast received: " + message, Toast.LENGTH_SHORT).show();

        if (listener != null) {
            listener.onMessageReceived(message);
        }
    }
}
