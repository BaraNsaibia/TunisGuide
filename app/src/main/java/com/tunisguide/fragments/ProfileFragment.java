package com.tunisguide.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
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
import com.tunisguide.data.DestinationRepository;
import com.tunisguide.database.DatabaseHelper;

public class ProfileFragment extends Fragment {

    private static final String PREFS_NAME = "tunisguide_prefs";
    private static final String KEY_LANGUAGE_INDEX = "pref_language_index";

    private TextView tvFavoritesCount, tvDestinationsCount, tvRatingsCount, tvCurrentLanguage;
    private MaterialCardView cardLanguage;

    private final String[] languages = {"English (US)", "Français (French)", "العربية (Arabic)"};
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
        tvDestinationsCount = view.findViewById(R.id.tvProfileDestinationsCount);
        tvRatingsCount = view.findViewById(R.id.tvProfileRatingsCount);
        tvCurrentLanguage = view.findViewById(R.id.tvCurrentLanguage);
        cardLanguage = view.findViewById(R.id.cardLanguagePreference);

        loadLanguagePreference();
        cardLanguage.setOnClickListener(v -> showLanguageDialog());
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getContext() != null) {
            DatabaseHelper db = DatabaseHelper.getInstance(requireContext());
            int count = db.getFavoriteCount();
            tvFavoritesCount.setText(String.valueOf(count));
            if (tvDestinationsCount != null) {
                int total = DestinationRepository.getInstance().getAllDestinations(null).size();
                tvDestinationsCount.setText(String.valueOf(total));
            }
            if (tvRatingsCount != null) {
                int ratedCount = db.getRatedCount();
                tvRatingsCount.setText(String.valueOf(ratedCount));
            }
            loadLanguagePreference();
        }
    }

    private void loadLanguagePreference() {
        if (getContext() == null) return;
        SharedPreferences prefs = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        selectedLanguageIndex = prefs.getInt(KEY_LANGUAGE_INDEX, 0);
        if (selectedLanguageIndex >= 0 && selectedLanguageIndex < languages.length) {
            tvCurrentLanguage.setText(languages[selectedLanguageIndex]);
        }
    }

    private void showLanguageDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle(R.string.settings_language);
        builder.setSingleChoiceItems(languages, selectedLanguageIndex, (dialog, which) -> {
            selectedLanguageIndex = which;
            tvCurrentLanguage.setText(languages[selectedLanguageIndex]);
            SharedPreferences prefs = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            prefs.edit().putInt(KEY_LANGUAGE_INDEX, selectedLanguageIndex).apply();
            Toast.makeText(requireContext(), "Language preference updated to " + languages[selectedLanguageIndex], Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}
