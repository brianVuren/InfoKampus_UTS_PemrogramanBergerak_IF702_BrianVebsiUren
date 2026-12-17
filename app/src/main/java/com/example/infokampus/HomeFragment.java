package com.example.infokampus;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    private static final String ARG_NAMA = "nama";
    private static final String ARG_STATUS = "status";

    public static HomeFragment newInstance(String nama, String status) {
        HomeFragment fragment = new HomeFragment();
        Bundle args = new Bundle();
        args.putString(ARG_NAMA, nama);
        args.putString(ARG_STATUS, status);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        TextView tvWelcomeName = view.findViewById(R.id.tvWelcomeName);
        TextView tvStatusBadge = view.findViewById(R.id.tvStatusBadge);
        TextView tvAccessDesc = view.findViewById(R.id.tvAccessDesc);
        LinearLayout layoutAdminFeatures = view.findViewById(R.id.layoutAdminFeatures);
        TextView tvUserNote = view.findViewById(R.id.tvUserNote);

        if (getArguments() != null) {
            String nama = getArguments().getString(ARG_NAMA);
            String status = getArguments().getString(ARG_STATUS);

            tvWelcomeName.setText(nama);

            if ("Admin".equals(status)) {
                tvStatusBadge.setText("Status Anda: Admin (Akses Penuh)");
                tvAccessDesc.setText("Sebagai Admin, Anda dapat mengakses semua fitur yang tersedia pada aplikasi ini.");
                layoutAdminFeatures.setVisibility(View.VISIBLE);
                tvUserNote.setVisibility(View.GONE);
            } else {
                tvStatusBadge.setText("Status Anda: User (Akses Terbatas)");
                tvAccessDesc.setText("Sebagai User, Anda hanya dapat mengakses beberapa fitur yang tersedia.");
                layoutAdminFeatures.setVisibility(View.GONE);
                tvUserNote.setVisibility(View.VISIBLE);
            }
        }
        return view;
    }
}
