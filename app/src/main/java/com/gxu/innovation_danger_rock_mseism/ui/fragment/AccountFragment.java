package com.gxu.innovation_danger_rock_mseism.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.gxu.innovation_danger_rock_mseism.R;
import com.gxu.innovation_danger_rock_mseism.ui.widget.BackgroundArcDrawable;


public class AccountFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_account_main, container, false);
        View arcBackground = root.findViewById(R.id.fragment_account_main_arc_background);
        arcBackground.setBackground(new BackgroundArcDrawable());
        return root;
    }
}
