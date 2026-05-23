package com.example.lab17;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private FlightStatusWatcher flightWatcher;
    private boolean isMonitoring = false;
    
    private Button btnToggle, btnEmit;
    private TextView statusDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialisation des composants
        flightWatcher = new FlightStatusWatcher();
        statusDisplay = findViewById(R.id.txt_watch_status);
        btnToggle = findViewById(R.id.btn_switch_receiver);
        btnEmit = findViewById(R.id.btn_trigger_custom);

        // Configuration des listeners
        btnToggle.setOnClickListener(view -> updateReceiverState());
        btnEmit.setOnClickListener(view -> broadcastLocalMessage());
    }

    private void updateReceiverState() {
        if (!isMonitoring) {
            // Activation dynamique de l'écouteur
            IntentFilter filter = new IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED);
            registerReceiver(flightWatcher, filter);
            
            isMonitoring = true;
            statusDisplay.setText("Statut : Surveillance ACTIF");
            btnToggle.setText("Arrêter la surveillance");
        } else {
            // Désactivation pour économiser les ressources
            unregisterReceiver(flightWatcher);
            
            isMonitoring = false;
            statusDisplay.setText("Statut : Surveillance INACTIF");
            btnToggle.setText("Démarrer la surveillance");
        }
    }

    private void broadcastLocalMessage() {
        Intent msgIntent = new Intent(UserActionReceiver.ACTION_INTERNAL_NOTIF);
        msgIntent.putExtra("payload", "Message envoyé depuis l'interface utilisateur !");
        
        // Envoi du broadcast au sein de l'application
        sendBroadcast(msgIntent);
        
        Toast.makeText(this, "Signal envoyé au récepteur !", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void stop() {
        super.onStop();
    }

    @Override
    protected void onDestroy() {
        // Nettoyage impératif pour éviter les fuites de contexte
        if (isMonitoring) {
            unregisterReceiver(flightWatcher);
            isMonitoring = false;
        }
        super.onDestroy();
    }
}
