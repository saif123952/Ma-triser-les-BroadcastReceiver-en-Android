package com.example.lab17;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

/**
 * Observateur pour les changements de l'état du mode avion.
 */
public class FlightStatusWatcher extends BroadcastReceiver {

    @Override
    public void onReceive(Context ctx, Intent data) {
        // Déclenché lors de la modification du mode avion
        if (Intent.ACTION_AIRPLANE_MODE_CHANGED.equals(data.getAction())) {
            
            boolean active = data.getBooleanExtra("state", false);
            
            String info = active 
                ? "Connectivité coupée : Mode Avion ON" 
                : "Connectivité rétablie : Mode Avion OFF";
            
            Toast.makeText(ctx, info, Toast.LENGTH_SHORT).show();
        }
    }
}
