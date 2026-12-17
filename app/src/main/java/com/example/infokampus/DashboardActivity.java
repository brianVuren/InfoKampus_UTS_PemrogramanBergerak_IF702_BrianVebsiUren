package com.example.infokampus;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class DashboardActivity extends AppCompatActivity {

    private String namaUser, statusUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        namaUser = getIntent().getStringExtra("NAMA_USER");
        statusUser = getIntent().getStringExtra("STATUS_USER");

        if (namaUser == null) namaUser = "Pengguna";
        if (statusUser == null) statusUser = "User";

        Button btnLogout = findViewById(R.id.btnLogout);
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        loadFragment(HomeFragment.newInstance(namaUser, statusUser));

        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                selectedFragment = HomeFragment.newInstance(namaUser, statusUser);
            } else if (id == R.id.nav_info) {
                selectedFragment = new InfoFragment();
            } else if (id == R.id.nav_profile) {
                selectedFragment = ProfileFragment.newInstance(namaUser, statusUser);
            }

            if (selectedFragment != null) {
                loadFragment(selectedFragment);
                return true;
            }
            return false;
        });

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}
