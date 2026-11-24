package com.tunisguide.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.tunisguide.R;
import com.tunisguide.activities.DestinationDetailActivity;
import com.tunisguide.adapters.CategoryAdapter;
import com.tunisguide.data.DestinationRepository;
import com.tunisguide.models.Destination;

import org.osmdroid.api.IMapController;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class MapFragment extends Fragment implements CategoryAdapter.OnCategorySelectedListener {

    private static final GeoPoint TUNISIA_CENTER = new GeoPoint(34.80, 9.5375);
    private static final double DEFAULT_ZOOM = 7.2;

    private MapView mapView;
    private IMapController mapController;
    private RecyclerView rvCategories;
    private CategoryAdapter categoryAdapter;

    private FloatingActionButton fabRecenter, fabZoomIn, fabZoomOut;

    // Preview Card
    private MaterialCardView cardPreview;
    private ImageView ivThumb;
    private TextView tvCategory, tvName, tvGov, tvRating, btnViewDetails;

    private List<Marker> currentMarkers = new ArrayList<>();
    private String currentCategory = "All";
    private int targetDestinationId = -1;

    public static MapFragment newInstance(int focusDestinationId) {
        MapFragment fragment = new MapFragment();
        Bundle args = new Bundle();
        args.putInt("focus_dest_id", focusDestinationId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Initialize osmdroid configuration
        Configuration.getInstance().load(requireContext(), PreferenceManager.getDefaultSharedPreferences(requireContext()));
        Configuration.getInstance().setUserAgentValue(requireContext().getPackageName());

        if (getArguments() != null) {
            targetDestinationId = getArguments().getInt("focus_dest_id", -1);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_map, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initViews(view);
        setupMap();
        setupCategories();
        setupControls();
        loadMarkers();

        if (targetDestinationId != -1) {
            focusDestination(targetDestinationId);
        }
    }

    private void initViews(View view) {
        mapView = view.findViewById(R.id.mapView);
        rvCategories = view.findViewById(R.id.rvMapCategories);
        fabRecenter = view.findViewById(R.id.fabRecenter);
        fabZoomIn = view.findViewById(R.id.fabZoomIn);
        fabZoomOut = view.findViewById(R.id.fabZoomOut);

        cardPreview = view.findViewById(R.id.cardMapPreview);
        ivThumb = view.findViewById(R.id.ivMapThumb);
        tvCategory = view.findViewById(R.id.tvMapCategory);
        tvName = view.findViewById(R.id.tvMapName);
        tvGov = view.findViewById(R.id.tvMapGov);
        tvRating = view.findViewById(R.id.tvMapRating);
        btnViewDetails = view.findViewById(R.id.btnMapViewDetails);
        ImageView btnClose = view.findViewById(R.id.btnMapClosePreview);
        if (btnClose != null) {
            btnClose.setOnClickListener(v -> cardPreview.setVisibility(View.GONE));
        }
    }

    private void setupMap() {
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);
        mapView.setBuiltInZoomControls(false);

        mapController = mapView.getController();
        mapController.setZoom(DEFAULT_ZOOM);
        mapController.setCenter(TUNISIA_CENTER);

        // Tap empty map area to dismiss preview card
        mapView.getOverlays().add(0, new org.osmdroid.views.overlay.Overlay() {
            @Override
            public boolean onSingleTapConfirmed(android.view.MotionEvent e, MapView mapView) {
                if (cardPreview != null && cardPreview.getVisibility() == View.VISIBLE) {
                    cardPreview.setVisibility(View.GONE);
                    return true;
                }
                return false;
            }
        });
    }

    private void setupCategories() {
        List<String> categories = Arrays.asList("All", "Culture", "Beaches", "Historical Places", "Desert", "Nature");
        categoryAdapter = new CategoryAdapter(requireContext(), categories, this);
        rvCategories.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        rvCategories.setAdapter(categoryAdapter);
    }

    private void setupControls() {
        fabRecenter.setOnClickListener(v -> {
            if (mapController != null) {
                mapController.animateTo(TUNISIA_CENTER);
                mapController.setZoom(DEFAULT_ZOOM);
            }
            cardPreview.setVisibility(View.GONE);
        });

        fabZoomIn.setOnClickListener(v -> {
            if (mapController != null) {
                mapController.setZoom(mapView.getZoomLevelDouble() + 1.0);
            }
        });

        fabZoomOut.setOnClickListener(v -> {
            if (mapController != null) {
                mapController.setZoom(mapView.getZoomLevelDouble() - 1.0);
            }
        });
    }

    private void loadMarkers() {
        // Clear old markers
        for (Marker m : currentMarkers) {
            mapView.getOverlays().remove(m);
        }
        currentMarkers.clear();

        List<Destination> destinations = DestinationRepository.getInstance().filterDestinations(
                requireContext(), null, currentCategory, null);

        for (Destination dest : destinations) {
            Marker marker = new Marker(mapView);
            GeoPoint point = new GeoPoint(dest.getLatitude(), dest.getLongitude());
            marker.setPosition(point);
            marker.setTitle(dest.getName());
            marker.setSnippet(dest.getGovernorate());
            marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);

            marker.setOnMarkerClickListener((m, mv) -> {
                showPreview(dest);
                if (mapController != null) {
                    mapController.animateTo(point);
                }
                return true;
            });

            mapView.getOverlays().add(marker);
            currentMarkers.add(marker);
        }

        mapView.invalidate();
    }

    private void showPreview(Destination dest) {
        ivThumb.setImageResource(dest.getImageResId());
        tvName.setText(dest.getName());
        tvGov.setText(dest.getGovernorate() + ", Tunisia");
        tvCategory.setText(dest.getCategory());
        tvRating.setText(String.format(Locale.US, "%.1f (%d reviews)", dest.getRating(), dest.getReviewCount()));

        btnViewDetails.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), DestinationDetailActivity.class);
            intent.putExtra(DestinationDetailActivity.EXTRA_DESTINATION_ID, dest.getId());
            startActivity(intent);
        });

        cardPreview.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), DestinationDetailActivity.class);
            intent.putExtra(DestinationDetailActivity.EXTRA_DESTINATION_ID, dest.getId());
            startActivity(intent);
        });

        cardPreview.bringToFront();
        cardPreview.setVisibility(View.VISIBLE);
    }

    public void focusDestination(int destId) {
        this.targetDestinationId = destId;
        if (getContext() == null) return;
        Destination dest = DestinationRepository.getInstance().getDestinationById(requireContext(), destId);
        if (dest != null && mapController != null) {
            GeoPoint point = new GeoPoint(dest.getLatitude(), dest.getLongitude());
            Runnable centerAction = () -> {
                if (mapController != null && getContext() != null) {
                    mapController.setZoom(13.5);
                    mapController.animateTo(point);
                    showPreview(dest);
                }
            };
            if (mapView.getWidth() > 0) {
                centerAction.run();
            } else {
                mapView.post(centerAction);
            }
        }
    }

    @Override
    public void onCategorySelected(String category) {
        this.currentCategory = category;
        loadMarkers();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (mapView != null) mapView.onResume();
    }

    @Override
    public void onPause() {
        super.onPause();
        if (mapView != null) mapView.onPause();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mapView != null) mapView.onDetach();
    }
}
