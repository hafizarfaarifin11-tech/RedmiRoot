package com.example.redmiroot;

import android.os.Bundle;
import android.app.Activity;
import android.widget.TextView;
import android.widget.Button;
import android.view.View;
import java.io.DataOutputStream;
import java.io.IOException;

public class MainActivity extends Activity {

    private TextView statusText;
    private Button btnRoot;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        statusText = findViewById(R.id.statusText);
        btnRoot = findViewById(R.id.btnRoot);

        updateStatus();

        btnRoot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performRoot();
            }
        });
    }

    private void updateStatus() {
        if (checkRootAccess()) {
            statusText.setText("✅ ROOT ACCESS IDUP KONTOLLL!");
            statusText.setTextColor(0xFF00FF00); // Hijau
        } else {
            statusText.setText("Tekan tombol di bawah untuk meminta akses Root.");
            statusText.setTextColor(0xFFFF0000); // Merah
        }
    }

    private void performRoot() {
        try {
            // Perintah sederhana untuk memverifikasi akses root
            Process process = Runtime.getRuntime().exec("su");
            DataOutputStream os = new DataOutputStream(process.getOutputStream());
            
            // Cek apakah perintah 'id' berhasil dijalankan sebagai root
            os.writeBytes("id\n");
            os.writeBytes("exit\n");
            os.flush();
            
            int exitValue = process.waitFor();
            
            if (exitValue == 0) {
                statusText.setText("✅ SUKSES! Akses Root Diperoleh.");
                statusText.setTextColor(0xFF00FF00);
            } else {
                statusText.setText("❌ Gagal mendapatkan akses Root. Coba lagi.");
                statusText.setTextColor(0xFFFF0000);
            }
        } catch (IOException | InterruptedException e) {
            statusText.setText("Error: " + e.getMessage());
        }
    }

    private boolean checkRootAccess() {
        try {
            Process process = Runtime.getRuntime().exec("su");
            DataOutputStream os = new DataOutputStream(process.getOutputStream());
            os.writeBytes("exit\n");
            os.flush();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
