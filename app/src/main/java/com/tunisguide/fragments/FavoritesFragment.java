package com.tunisguide.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.tunisguide.R;
import com.tunisguide.activities.DestinationDetailActivity;
import com.tunisguide.activities.MainActivity;
import com.tunisguide.adapters.DestinationCardAdapter;
import com.tunisguide.data.DestinationRepository;
import com.tunisguide.models.Destination;

import java.util.List;

public class FavoritesFragment extends Fragment implements DestinationCardAdapter.OnDestinationClickListener {

    private TextView tvCount;
    private RecyclerView rvFavorites;
    private LinearLayout layoutEmpty;
    private MaterialButton btnExploreNow;
    private DestinationCardAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_favorites, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        tvCount = view.findViewById(R.id.tvFavoritesCount);
        rvFavorites = view.findViewById(R.id.rvFavorites);
        layoutEmpty = view.findViewById(R.id.layoutEmptyFavorites);
        btnExploreNow = view.findViewById(R.id.btnExploreNow);

        adapter = new DestinationCardAdapter(requireContext(), this);
        rvFavorites.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvFavorites.setAdapter(adapter);

        btnExploreNow.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToTab(R.id.navigation_explore, null);
            }
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        loadFavorites();
    }

    private void loadFavorites() {
        if (getContext() == null) return;
        List<Destination> favorites = DestinationRepository.getInstance().getFavoriteDestinations(requireContext());
        adapter.setItems(favorites);

        int count = favorites.size();
        tvCount.setText(count + " saved destination" + (count == 1 ? "" : "s"));

        if (count == 0) {
            layoutEmpty.setVisibility(View.VISIBLE);
            rvFavorites.setVisibility(View.GONE);
        } else {
            layoutEmpty.setVisibility(View.GONE);
            rvFavorites.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onDestinationClick(Destination destination) {
        Intent intent = new Intent(requireContext(), DestinationDetailActivity.class);
        intent.putExtra(DestinationDetailActivity.EXTRA_DESTINATION_ID, destination.getId());
        startActivity(intent);
    }

    @Override
    public void onFavoriteClick(Destination destination, boolean isFavorite) {
        loadFavorites();
    }
}
