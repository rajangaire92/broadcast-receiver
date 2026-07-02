package com.example.broadcastdemo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.widget.Toast;

public class ConnectivityReceiver extends BroadcastReceiver {

    public interface OnNetworkChangeListener {
        void onNetworkChanged(String status);
    }

    private final OnNetworkChangeListener listener;

    public ConnectivityReceiver(OnNetworkChangeListener listener) {
        this.listener = listener;
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        boolean isConnected = activeNetwork != null && activeNetwork.isConnectedOrConnecting();

        String status;
        if (isConnected) {
            status = "Connected to " + activeNetwork.getTypeName();
        } else {
            status = "Disconnected";
        }

        Toast.makeText(context, "Network Status: " + status, Toast.LENGTH_SHORT).show();

        if (listener != null) {
            listener.onNetworkChanged(status);
        }
    }
}
