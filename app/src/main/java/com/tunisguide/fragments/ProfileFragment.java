package com.tunisguide.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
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
import com.tunisguide.activities.AuthActivity;
import com.tunisguide.data.DestinationRepository;
import com.tunisguide.database.DatabaseHelper;
import com.tunisguide.utils.SessionManager;

public class ProfileFragment extends Fragment {

    private static final String PREFS_NAME = "tunisguide_prefs";
    private static final String KEY_LANGUAGE_INDEX = "pref_language_index";

    private TextView tvProfileName, tvProfileEmail, tvFavoritesCount, tvDestinationsCount, tvRatingsCount, tvCurrentLanguage;
    private MaterialCardView cardLanguage, cardLogout;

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
        tvProfileName = view.findViewById(R.id.tvProfileName);
        tvProfileEmail = view.findViewById(R.id.tvProfileEmail);
        tvFavoritesCount = view.findViewById(R.id.tvProfileFavoritesCount);
        tvDestinationsCount = view.findViewById(R.id.tvProfileDestinationsCount);
        tvRatingsCount = view.findViewById(R.id.tvProfileRatingsCount);
        tvCurrentLanguage = view.findViewById(R.id.tvCurrentLanguage);
        cardLanguage = view.findViewById(R.id.cardLanguagePreference);
        cardLogout = view.findViewById(R.id.cardLogout);

        loadSessionInfo();
        loadLanguagePreference();
        cardLanguage.setOnClickListener(v -> showLanguageDialog());
        if (cardLogout != null) {
            cardLogout.setOnClickListener(v -> performLogout());
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getContext() != null) {
            loadSessionInfo();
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

    private void loadSessionInfo() {
        if (getContext() == null) return;
        if (tvProfileName != null) {
            tvProfileName.setText(SessionManager.getUserName(requireContext()));
        }
        if (tvProfileEmail != null) {
            String email = SessionManager.getUserEmail(requireContext());
            String role = SessionManager.getUserRole(requireContext());
            tvProfileEmail.setText(email + " • " + role);
        }
    }

    private void performLogout() {
        if (getContext() == null) return;
        SessionManager.logout(requireContext());
        Toast.makeText(requireContext(), "Déconnexion réussie", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(requireContext(), AuthActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        if (getActivity() != null) {
            getActivity().finish();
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
