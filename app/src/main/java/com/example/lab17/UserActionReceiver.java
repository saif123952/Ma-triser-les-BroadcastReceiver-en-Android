package com.example.lab17;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

/**
 * Récepteur pour les événements personnalisés déclenchés par l'utilisateur.
 */
public class UserActionReceiver extends BroadcastReceiver {
    public static final String ACTION_INTERNAL_NOTIF = "com.example.lab17.NOTIF_INTERNE";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (ACTION_INTERNAL_NOTIF.equals(intent.getAction())) {
            String val = intent.getStringExtra("payload");
            Toast.makeText(context, "Événement capturé : " + val, Toast.LENGTH_SHORT).show();
        }
    }
}
