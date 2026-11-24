package com.tunisguide.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.tunisguide.R;
import com.tunisguide.activities.DestinationDetailActivity;
import com.tunisguide.activities.MainActivity;
import com.tunisguide.adapters.CategoryAdapter;
import com.tunisguide.adapters.DestinationCardAdapter;
import com.tunisguide.adapters.DestinationPopularAdapter;
import com.tunisguide.data.DestinationRepository;
import com.tunisguide.database.DatabaseHelper;
import com.tunisguide.models.Destination;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class HomeFragment extends Fragment implements
        DestinationPopularAdapter.OnDestinationClickListener,
        DestinationCardAdapter.OnDestinationClickListener,
        CategoryAdapter.OnCategorySelectedListener {

    private ImageView ivFeaturedPhoto, btnFeaturedFavorite, btnHeaderMap;
    private TextView tvFeaturedCategory, tvFeaturedName, tvFeaturedGov, tvFeaturedRating;
    private MaterialCardView cardFeatured, cardSearchBar;
    private TextView btnViewAllPopular;

    private RecyclerView rvCategories, rvPopular, rvRecommended;
    private CategoryAdapter categoryAdapter;
    private DestinationPopularAdapter popularAdapter;
    private DestinationCardAdapter recommendedAdapter;

    private Destination featuredDestination;
    private String currentCategory = "All";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initViews(view);
        setupCategories();
        setupFeatured();
        setupPopular();
        setupRecommended();
        setupActions();
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshData();
    }

    private void initViews(View view) {
        ivFeaturedPhoto = view.findViewById(R.id.ivFeaturedPhoto);
        btnFeaturedFavorite = view.findViewById(R.id.btnFeaturedFavorite);
        btnHeaderMap = view.findViewById(R.id.btnHeaderMap);
        tvFeaturedCategory = view.findViewById(R.id.tvFeaturedCategory);
        tvFeaturedName = view.findViewById(R.id.tvFeaturedName);
        tvFeaturedGov = view.findViewById(R.id.tvFeaturedGov);
        tvFeaturedRating = view.findViewById(R.id.tvFeaturedRating);
        cardFeatured = view.findViewById(R.id.cardFeatured);
        cardSearchBar = view.findViewById(R.id.cardSearchBar);
        btnViewAllPopular = view.findViewById(R.id.btnViewAllPopular);

        rvCategories = view.findViewById(R.id.rvCategories);
        rvPopular = view.findViewById(R.id.rvPopular);
        rvRecommended = view.findViewById(R.id.rvRecommended);
    }

    private void setupCategories() {
        List<String> categories = Arrays.asList("All", "Culture", "Beaches", "Historical", "Desert", "Nature");
        categoryAdapter = new CategoryAdapter(requireContext(), categories, this);
        rvCategories.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        rvCategories.setAdapter(categoryAdapter);
    }

    private void setupFeatured() {
        featuredDestination = DestinationRepository.getInstance().getPrimaryFeatured(requireContext());
        if (featuredDestination != null) {
            ivFeaturedPhoto.setImageResource(featuredDestination.getImageResId());
            tvFeaturedName.setText(featuredDestination.getName());
            tvFeaturedGov.setText(featuredDestination.getGovernorate() + ", Tunisia");
            tvFeaturedCategory.setText("★ MUST VISIT");
            tvFeaturedRating.setText(String.format(Locale.US, "%.1f (%dk)", featuredDestination.getRating(), (featuredDestination.getReviewCount() / 1000)));

            updateFeaturedFavoriteIcon(featuredDestination.isFavorite());

            cardFeatured.setOnClickListener(v -> openDetails(featuredDestination));
            btnFeaturedFavorite.setOnClickListener(v -> toggleFeaturedFavorite());
        }
    }

    private void toggleFeaturedFavorite() {
        if (featuredDestination == null) return;
        boolean newState = !featuredDestination.isFavorite();
        featuredDestination.setFavorite(newState);
        DatabaseHelper db = DatabaseHelper.getInstance(requireContext());
        if (newState) {
            db.addFavorite(featuredDestination.getId());
            Toast.makeText(requireContext(), featuredDestination.getName() + " " + getString(R.string.added_to_favorites), Toast.LENGTH_SHORT).show();
        } else {
            db.removeFavorite(featuredDestination.getId());
            Toast.makeText(requireContext(), featuredDestination.getName() + " " + getString(R.string.removed_from_favorites), Toast.LENGTH_SHORT).show();
        }
        updateFeaturedFavoriteIcon(newState);
        refreshData();
    }

    private void updateFeaturedFavoriteIcon(boolean isFavorite) {
        if (isFavorite) {
            btnFeaturedFavorite.setImageResource(R.drawable.ic_favorite);
            btnFeaturedFavorite.setColorFilter(getResources().getColor(R.color.heart_red));
        } else {
            btnFeaturedFavorite.setImageResource(R.drawable.ic_favorite_border);
            btnFeaturedFavorite.setColorFilter(getResources().getColor(R.color.text_muted));
        }
    }

    private void setupPopular() {
        popularAdapter = new DestinationPopularAdapter(requireContext(), this);
        rvPopular.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        rvPopular.setAdapter(popularAdapter);
    }

    private void setupRecommended() {
        recommendedAdapter = new DestinationCardAdapter(requireContext(), this);
        rvRecommended.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvRecommended.setAdapter(recommendedAdapter);
    }

    private void setupActions() {
        cardSearchBar.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToTab(R.id.navigation_explore, null);
            }
        });

        btnViewAllPopular.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToTab(R.id.navigation_explore, null);
            }
        });

        btnHeaderMap.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToTab(R.id.navigation_map, null);
            }
        });
    }

    private void refreshData() {
        if (getContext() == null) return;
        List<Destination> filtered;
        if ("All".equalsIgnoreCase(currentCategory)) {
            filtered = DestinationRepository.getInstance().getPopularDestinations(requireContext());
            popularAdapter.setItems(filtered);
            recommendedAdapter.setItems(DestinationRepository.getInstance().getAllDestinations(requireContext()));
        } else {
            filtered = DestinationRepository.getInstance().filterDestinations(requireContext(), null, currentCategory, null);
            popularAdapter.setItems(filtered);
            recommendedAdapter.setItems(filtered);
        }

        if (featuredDestination != null) {
            updateFeaturedFavoriteIcon(DatabaseHelper.getInstance(requireContext()).isFavorite(featuredDestination.getId()));
        }
    }

    @Override
    public void onCategorySelected(String category) {
        this.currentCategory = category;
        refreshData();
    }

    @Override
    public void onDestinationClick(Destination destination) {
        openDetails(destination);
    }

    @Override
    public void onFavoriteClick(Destination destination, boolean isFavorite) {
        if (featuredDestination != null && featuredDestination.getId() == destination.getId()) {
            updateFeaturedFavoriteIcon(isFavorite);
        }
    }

    private void openDetails(Destination destination) {
        Intent intent = new Intent(requireContext(), DestinationDetailActivity.class);
        intent.putExtra(DestinationDetailActivity.EXTRA_DESTINATION_ID, destination.getId());
        startActivity(intent);
    }
}
