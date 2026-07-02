package com.example.broadcastdemo;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Custom action name for our own broadcast. Using the app's package name
    // as a prefix avoids clashing with actions from other apps.
    public static final String CUSTOM_ACTION = "com.example.broadcastdemo.CUSTOM_ACTION";

    private TextView tvCustomMessage;
    private TextView tvBatteryLevel;
    private TextView tvAirplaneMode;
    private TextView tvSms;
    private TextView tvConnectivity;

    private CustomBroadcastReceiver customBroadcastReceiver;
    private BatteryReceiver batteryReceiver;
    private AirplaneModeReceiver airplaneModeReceiver;
    private SmsReceiver smsReceiver;
    private ConnectivityReceiver connectivityReceiver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvCustomMessage = findViewById(R.id.tvCustomMessage);
        tvBatteryLevel = findViewById(R.id.tvBatteryLevel);
        tvAirplaneMode = findViewById(R.id.tvAirplaneMode);
        tvSms = findViewById(R.id.tvSms);
        tvConnectivity = findViewById(R.id.tvConnectivity);
        Button btnSendBroadcast = findViewById(R.id.btnSendBroadcast);

        // Create the receivers and tell them how to update our UI
        customBroadcastReceiver = new CustomBroadcastReceiver(
                message -> tvCustomMessage.setText("Received: " + message)
        );

        batteryReceiver = new BatteryReceiver(
                percentage -> tvBatteryLevel.setText("Battery Level: " + percentage + "%")
        );

        airplaneModeReceiver = new AirplaneModeReceiver(
                isEnabled -> tvAirplaneMode.setText("Airplane Mode: " + (isEnabled ? "ON" : "OFF"))
        );

        smsReceiver = new SmsReceiver(
                (sender, message) -> tvSms.setText("From " + sender + ": " + message)
        );

        connectivityReceiver = new ConnectivityReceiver(
                status -> tvConnectivity.setText("Network: " + status)
        );

        // Initial check for Airplane Mode
        updateAirplaneModeUI();

        // Clicking the button sends our custom broadcast
        btnSendBroadcast.setOnClickListener(v -> {
            Intent intent = new Intent(CUSTOM_ACTION);
            intent.putExtra("message", "Hello from Button Click!");
            intent.setPackage(getPackageName()); // keep it inside our own app
            sendBroadcast(intent);
        });

        // Request SMS permission if not already granted
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (checkSelfPermission(android.Manifest.permission.RECEIVE_SMS) != android.content.pm.PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{android.Manifest.permission.RECEIVE_SMS}, 101);
            }
        }
    }

    private void updateAirplaneModeUI() {
        boolean isEnabled = Settings.Global.getInt(getContentResolver(), Settings.Global.AIRPLANE_MODE_ON, 0) != 0;
        tvAirplaneMode.setText("Airplane Mode: " + (isEnabled ? "ON" : "OFF"));
    }

    @Override
    protected void onStart() {
        super.onStart();

        // Register the custom receiver
        IntentFilter customFilter = new IntentFilter(CUSTOM_ACTION);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            // Android 13+ requires explicitly declaring exported state
            registerReceiver(customBroadcastReceiver, customFilter, RECEIVER_NOT_EXPORTED);
        } else {
            registerReceiver(customBroadcastReceiver, customFilter);
        }

        // Register the battery receiver (system broadcasts can't be declared in the Manifest)
        IntentFilter batteryFilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
        registerReceiver(batteryReceiver, batteryFilter);

        // Register the airplane mode receiver
        IntentFilter airplaneFilter = new IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED);
        registerReceiver(airplaneModeReceiver, airplaneFilter);

        // Register the SMS receiver
        IntentFilter smsFilter = new IntentFilter("android.provider.Telephony.SMS_RECEIVED");
        registerReceiver(smsReceiver, smsFilter);

        // Register the connectivity receiver
        IntentFilter connectivityFilter = new IntentFilter(android.net.ConnectivityManager.CONNECTIVITY_ACTION);
        registerReceiver(connectivityReceiver, connectivityFilter);
    }

    @Override
    protected void onStop() {
        super.onStop();
        // Always unregister to avoid leaks/crashes
        unregisterReceiver(customBroadcastReceiver);
        unregisterReceiver(batteryReceiver);
        unregisterReceiver(airplaneModeReceiver);
        unregisterReceiver(smsReceiver);
        unregisterReceiver(connectivityReceiver);
    }
}
