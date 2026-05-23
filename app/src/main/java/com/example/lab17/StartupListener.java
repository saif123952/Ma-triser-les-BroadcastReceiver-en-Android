package com.example.lab17;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

/**
 * Détecteur de démarrage du système.
 */
public class StartupListener extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
            Toast.makeText(context, "Système prêt - Initialisation du lab terminée !", Toast.LENGTH_LONG).show();
        }
    }
}
