package com.example.infokampus;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText etUser = findViewById(R.id.etRegUsername);
        EditText etPass = findViewById(R.id.etRegPassword);
        Spinner spStatus = findViewById(R.id.spRegStatus);
        Button btnRegister = findViewById(R.id.btnRegister);
        Button btnReset = findViewById(R.id.btnRegReset);
        TextView tvToLogin = findViewById(R.id.tvToLogin);

        String[] statusOptions = {"Admin", "User"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, statusOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spStatus.setAdapter(adapter);

        // Sesuai instruksi soal: tombol Register tidak memiliki aksi apapun saat diklik
        btnRegister.setOnClickListener(v -> {
        });

        btnReset.setOnClickListener(v -> {
            etUser.setText("");
            etPass.setText("");
            spStatus.setSelection(0);
        });

        tvToLogin.setOnClickListener(v -> finish());
    }
}
