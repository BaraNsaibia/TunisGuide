package com.tunisguide.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.tunisguide.R;
import com.tunisguide.activities.DestinationDetailActivity;
import com.tunisguide.adapters.CategoryAdapter;
import com.tunisguide.adapters.DestinationCardAdapter;
import com.tunisguide.data.DestinationRepository;
import com.tunisguide.models.Destination;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ExploreFragment extends Fragment implements
        DestinationCardAdapter.OnDestinationClickListener,
        CategoryAdapter.OnCategorySelectedListener {

    private EditText etSearch;
    private ImageView btnClearSearch;
    private RecyclerView rvExploreCategories, rvDestinations;
    private Spinner spinnerGov, spinnerSort;
    private TextView tvResultsCount;
    private LinearLayout layoutEmpty;
    private Button btnResetFilters;

    private CategoryAdapter categoryAdapter;
    private DestinationCardAdapter cardAdapter;

    private String currentQuery = "";
    private String currentCategory = "All";
    private String currentGovernorate = "All Governorates";
    private int currentSortIndex = 0; // 0 = Popular, 1 = Rating, 2 = Name A-Z

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_explore, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initViews(view);
        setupCategories();
        setupSpinners();
        setupSearch();
        setupList();
        setupReset();
    }

    @Override
    public void onResume() {
        super.onResume();
        applyFiltersAndSort();
    }

    private void initViews(View view) {
        etSearch = view.findViewById(R.id.etSearch);
        btnClearSearch = view.findViewById(R.id.btnClearSearch);
        rvExploreCategories = view.findViewById(R.id.rvExploreCategories);
        rvDestinations = view.findViewById(R.id.rvDestinations);
        spinnerGov = view.findViewById(R.id.spinnerGovernorate);
        spinnerSort = view.findViewById(R.id.spinnerSort);
        tvResultsCount = view.findViewById(R.id.tvResultsCount);
        layoutEmpty = view.findViewById(R.id.layoutEmptyExplore);
        btnResetFilters = view.findViewById(R.id.btnResetFilters);
    }

    private void setupCategories() {
        List<String> categories = Arrays.asList("All", "Culture", "Beaches", "Historical Places", "Desert", "Nature");
        categoryAdapter = new CategoryAdapter(requireContext(), categories, this);
        rvExploreCategories.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        rvExploreCategories.setAdapter(categoryAdapter);
    }

    private void setupSpinners() {
        // Governorates Spinner
        List<String> govs = DestinationRepository.getInstance().getAllGovernorates();
        ArrayAdapter<String> govAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, govs);
        spinnerGov.setAdapter(govAdapter);
        spinnerGov.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                currentGovernorate = govs.get(position);
                applyFiltersAndSort();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Sort Spinner
        List<String> sorts = Arrays.asList("Sort: Popularity", "Sort: Top Rated", "Sort: Name (A-Z)");
        ArrayAdapter<String> sortAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, sorts);
        spinnerSort.setAdapter(sortAdapter);
        spinnerSort.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                currentSortIndex = position;
                applyFiltersAndSort();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setupSearch() {
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                currentQuery = s.toString();
                btnClearSearch.setVisibility(currentQuery.isEmpty() ? View.GONE : View.VISIBLE);
                applyFiltersAndSort();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        btnClearSearch.setOnClickListener(v -> etSearch.setText(""));
    }

    private void setupList() {
        cardAdapter = new DestinationCardAdapter(requireContext(), this);
        rvDestinations.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvDestinations.setAdapter(cardAdapter);
    }

    private void setupReset() {
        btnResetFilters.setOnClickListener(v -> {
            etSearch.setText("");
            currentCategory = "All";
            categoryAdapter.setSelectedCategory("All");
            spinnerGov.setSelection(0);
            spinnerSort.setSelection(0);
            applyFiltersAndSort();
        });
    }

    private void applyFiltersAndSort() {
        if (getContext() == null) return;
        List<Destination> results = DestinationRepository.getInstance().filterDestinations(
                requireContext(),
                currentQuery,
                currentCategory,
                currentGovernorate
        );

        // Apply Sorting
        switch (currentSortIndex) {
            case 1: // Top Rated
                Collections.sort(results, (a, b) -> Float.compare(b.getRating(), a.getRating()));
                break;
            case 2: // Name A-Z
                Collections.sort(results, (a, b) -> a.getName().compareToIgnoreCase(b.getName()));
                break;
            case 0: // Popular
            default:
                Collections.sort(results, (a, b) -> Integer.compare(b.getReviewCount(), a.getReviewCount()));
                break;
        }

        cardAdapter.setItems(results);
        tvResultsCount.setText("Showing " + results.size() + " destination" + (results.size() == 1 ? "" : "s"));

        if (results.isEmpty()) {
            layoutEmpty.setVisibility(View.VISIBLE);
            rvDestinations.setVisibility(View.GONE);
        } else {
            layoutEmpty.setVisibility(View.GONE);
            rvDestinations.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onCategorySelected(String category) {
        this.currentCategory = category;
        applyFiltersAndSort();
    }

    @Override
    public void onDestinationClick(Destination destination) {
        Intent intent = new Intent(requireContext(), DestinationDetailActivity.class);
        intent.putExtra(DestinationDetailActivity.EXTRA_DESTINATION_ID, destination.getId());
        startActivity(intent);
    }

    @Override
    public void onFavoriteClick(Destination destination, boolean isFavorite) {
        // State managed inside adapter and DB
    }
}
