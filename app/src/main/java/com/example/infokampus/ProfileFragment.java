package com.example.infokampus;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class ProfileFragment extends Fragment {

    public static ProfileFragment newInstance(String nama, String status) {
        ProfileFragment fragment = new ProfileFragment();
        Bundle args = new Bundle();
        args.putString("nama", nama);
        args.putString("status", status);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);
        TextView tvName = view.findViewById(R.id.tvProfileName);
        TextView tvStatus = view.findViewById(R.id.tvProfileStatus);

        if (getArguments() != null) {
            tvName.setText(getArguments().getString("nama"));
            tvStatus.setText("Status: " + getArguments().getString("status"));
        }
        return view;
    }
}
