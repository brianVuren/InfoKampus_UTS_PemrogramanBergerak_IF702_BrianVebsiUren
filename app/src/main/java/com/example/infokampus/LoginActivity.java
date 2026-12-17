package com.example.infokampus;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Spinner spStatus;
    private Button btnLogin, btnReset;
    private TextView tvToRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        spStatus = findViewById(R.id.spStatus);
        btnLogin = findViewById(R.id.btnLogin);
        btnReset = findViewById(R.id.btnReset);
        tvToRegister = findViewById(R.id.tvToRegister);

        String[] statusOptions = {"Admin", "User"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, statusOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spStatus.setAdapter(adapter);

        btnLogin.setOnClickListener(v -> {
            String user = etUsername.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();
            String status = spStatus.getSelectedItem().toString();

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Username dan Password wajib diisi!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (status.equals("Admin") && user.equals("admin") && pass.equals("admin123")) {
                pindahKeDashboard("Andi Pratama (Admin)", "Admin");
            } else if (status.equals("User") && user.equals("mahasiswa") && pass.equals("user123")) {
                pindahKeDashboard("Andi Pratama", "User");
            } else {
                Toast.makeText(this, "Username, Password, atau Status tidak sesuai!", Toast.LENGTH_SHORT).show();
            }
        });

        btnReset.setOnClickListener(v -> {
            etUsername.setText("");
            etPassword.setText("");
            spStatus.setSelection(0);
            etUsername.requestFocus();
        });

        tvToRegister.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
        });
    }

    private void pindahKeDashboard(String namaLengkap, String status) {
        Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
        intent.putExtra("NAMA_USER", namaLengkap);
        intent.putExtra("STATUS_USER", status);
        startActivity(intent);
        finish();
    }
}
