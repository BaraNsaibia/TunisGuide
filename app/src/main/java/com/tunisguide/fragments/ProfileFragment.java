package com.tunisguide.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.card.MaterialCardView;
import com.tunisguide.R;
import com.tunisguide.database.DatabaseHelper;

public class ProfileFragment extends Fragment {

    private TextView tvFavoritesCount, tvCurrentLanguage;
    private MaterialCardView cardLanguage;

    private String[] languages = {"English (US)", "Français (French)", "العربية (Arabic)"};
    private int selectedLanguageIndex = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        tvFavoritesCount = view.findViewById(R.id.tvProfileFavoritesCount);
        tvCurrentLanguage = view.findViewById(R.id.tvCurrentLanguage);
        cardLanguage = view.findViewById(R.id.cardLanguagePreference);

        cardLanguage.setOnClickListener(v -> showLanguageDialog());
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getContext() != null) {
            int count = DatabaseHelper.getInstance(requireContext()).getFavoriteCount();
            tvFavoritesCount.setText(String.valueOf(count));
        }
    }

    private void showLanguageDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle(R.string.settings_language);
        builder.setSingleChoiceItems(languages, selectedLanguageIndex, (dialog, which) -> {
            selectedLanguageIndex = which;
            tvCurrentLanguage.setText(languages[selectedLanguageIndex]);
            Toast.makeText(requireContext(), "Language preference updated to " + languages[selectedLanguageIndex], Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}
