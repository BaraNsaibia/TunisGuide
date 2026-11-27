package com.tunisguide.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.tunisguide.R;
import com.tunisguide.api.CurrentWeather;
import com.tunisguide.api.RetrofitClient;
import com.tunisguide.api.WeatherResponse;
import com.tunisguide.data.DestinationRepository;
import com.tunisguide.database.DatabaseHelper;
import com.tunisguide.models.Destination;

import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DestinationDetailActivity extends AppCompatActivity {

    public static final String EXTRA_DESTINATION_ID = "extra_destination_id";

    private Destination destination;
    private ImageView ivHero, btnBack, btnShare, btnFavorite, btnRefreshWeather;
    private TextView tvCategory, tvTitle, tvGov, tvRating, tvReviewCount;
    private TextView tvDescription, tvHistory, tvCoordinates;
    private LinearLayout layoutAttractions;

    // Interactive rating components
    private final ImageView[] starViews = new ImageView[5];
    private TextView tvRatingFeedback, btnResetRating;
    private MaterialCardView cardRateDestination;
    private View layoutHeaderRating;
    private androidx.core.widget.NestedScrollView scrollDetail;

    // Weather components
    private ProgressBar pbWeather;
    private LinearLayout layoutWeatherContent;
    private TextView tvWeatherTemp, tvWeatherCondition, tvWeatherHumidity, tvWeatherWind, tvWeatherError;
    private MaterialButton btnViewOnMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_destination_detail);

        int destId = getIntent().getIntExtra(EXTRA_DESTINATION_ID, 1);
        destination = DestinationRepository.getInstance().getDestinationById(this, destId);

        if (destination == null) {
            Toast.makeText(this, "Destination not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        initViews();
        populateData();
        setupListeners();
        fetchLiveWeather();
    }

    private void initViews() {
        ivHero = findViewById(R.id.ivDetailHero);
        btnBack = findViewById(R.id.btnBack);
        btnShare = findViewById(R.id.btnShare);
        btnFavorite = findViewById(R.id.btnDetailFavorite);
        btnRefreshWeather = findViewById(R.id.btnRefreshWeather);

        tvCategory = findViewById(R.id.tvDetailCategory);
        tvTitle = findViewById(R.id.tvDetailTitle);
        tvGov = findViewById(R.id.tvDetailGov);
        tvRating = findViewById(R.id.tvDetailRating);
        tvReviewCount = findViewById(R.id.tvDetailReviewCount);
        tvDescription = findViewById(R.id.tvDetailDescription);
        tvHistory = findViewById(R.id.tvDetailHistory);
        tvCoordinates = findViewById(R.id.tvCoordinates);
        layoutAttractions = findViewById(R.id.layoutAttractionsList);

        // Rating Views
        starViews[0] = findViewById(R.id.star1);
        starViews[1] = findViewById(R.id.star2);
        starViews[2] = findViewById(R.id.star3);
        starViews[3] = findViewById(R.id.star4);
        starViews[4] = findViewById(R.id.star5);
        tvRatingFeedback = findViewById(R.id.tvRatingFeedback);
        btnResetRating = findViewById(R.id.btnResetRating);
        cardRateDestination = findViewById(R.id.cardRateDestination);
        layoutHeaderRating = findViewById(R.id.layoutHeaderRating);
        scrollDetail = findViewById(R.id.scrollDetail);

        pbWeather = findViewById(R.id.pbWeatherLoading);
        layoutWeatherContent = findViewById(R.id.layoutWeatherContent);
        tvWeatherTemp = findViewById(R.id.tvWeatherTemp);
        tvWeatherCondition = findViewById(R.id.tvWeatherCondition);
        tvWeatherHumidity = findViewById(R.id.tvWeatherHumidity);
        tvWeatherWind = findViewById(R.id.tvWeatherWind);
        tvWeatherError = findViewById(R.id.tvWeatherError);
        btnViewOnMap = findViewById(R.id.btnViewOnMap);
    }

    private void populateData() {
        ivHero.setImageResource(destination.getImageResId());
        tvTitle.setText(destination.getName());
        tvCategory.setText(destination.getCategory());
        tvGov.setText(destination.getGovernorate() + ", Tunisia");
        tvDescription.setText(destination.getFullDescription());
        tvHistory.setText(destination.getHistoricalOverview());

        tvCoordinates.setText(String.format(Locale.US, "%.4f° N, %.4f° E", destination.getLatitude(), destination.getLongitude()));

        updateFavoriteButton(destination.isFavorite());

        // Load & display user rating
        float savedRating = DatabaseHelper.getInstance(this).getRating(destination.getId());
        destination.setUserRating(savedRating);
        updateRatingDisplay(savedRating);

        // Populate Attractions
        layoutAttractions.removeAllViews();
        for (String attraction : destination.getAttractions()) {
            TextView tvAttraction = new TextView(this);
            tvAttraction.setText("✦  " + attraction);
            tvAttraction.setTextSize(14);
            tvAttraction.setTextColor(getResources().getColor(R.color.text_navy));
            tvAttraction.setPadding(0, 8, 0, 8);
            layoutAttractions.addView(tvAttraction);
        }
    }

    private void updateRatingDisplay(float userRating) {
        int ratingInt = Math.round(userRating);
        for (int i = 0; i < 5; i++) {
            if (i < ratingInt) {
                starViews[i].setImageResource(R.drawable.ic_star);
                starViews[i].setColorFilter(0xFFF59E0B);
            } else {
                starViews[i].setImageResource(R.drawable.ic_star_border);
                starViews[i].setColorFilter(getResources().getColor(R.color.text_muted));
            }
        }

        if (userRating > 0f) {
            String label;
            if (userRating >= 5f) label = "5.0 ★ Exceptional!";
            else if (userRating >= 4f) label = String.format(Locale.US, "%.0f.0 ★ Great experience!", userRating);
            else if (userRating >= 3f) label = String.format(Locale.US, "%.0f.0 ★ Good visit", userRating);
            else label = String.format(Locale.US, "%.0f.0 ★ Needs improvement", userRating);

            tvRatingFeedback.setText("Your Rating: " + label + " (Saved)");
            tvRatingFeedback.setTextColor(getResources().getColor(R.color.primary));
            btnResetRating.setVisibility(View.VISIBLE);

            tvRating.setText(String.format(Locale.US, "%.1f", destination.getEffectiveRating()));
            tvReviewCount.setText(String.format(Locale.US, " (%d reviews • You rated %.0f★)",
                    destination.getEffectiveReviewCount(), userRating));
        } else {
            tvRatingFeedback.setText("Tap a star to rate this destination");
            tvRatingFeedback.setTextColor(getResources().getColor(R.color.text_secondary));
            btnResetRating.setVisibility(View.GONE);

            tvRating.setText(String.format(Locale.US, "%.1f", destination.getRating()));
            tvReviewCount.setText(String.format(Locale.US, " (%d reviews)", destination.getReviewCount()));
        }
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());

        // Setup 5 Interactive Stars
        for (int i = 0; i < 5; i++) {
            final float ratedValue = i + 1.0f;
            starViews[i].setOnClickListener(v -> {
                destination.setUserRating(ratedValue);
                DatabaseHelper.getInstance(this).saveRating(destination.getId(), ratedValue);
                updateRatingDisplay(ratedValue);
                Toast.makeText(this, "Thank you! You rated " + destination.getName() + " " + (int)ratedValue + " ★", Toast.LENGTH_SHORT).show();
            });
        }

        btnResetRating.setOnClickListener(v -> {
            destination.setUserRating(0f);
            DatabaseHelper.getInstance(this).removeRating(destination.getId());
            updateRatingDisplay(0f);
            Toast.makeText(this, "Rating removed", Toast.LENGTH_SHORT).show();
        });

        if (layoutHeaderRating != null && scrollDetail != null && cardRateDestination != null) {
            layoutHeaderRating.setOnClickListener(v -> {
                scrollDetail.post(() -> scrollDetail.smoothScrollTo(0, cardRateDestination.getTop()));
            });
        }

        btnFavorite.setOnClickListener(v -> {
            boolean newState = !destination.isFavorite();
            destination.setFavorite(newState);
            DatabaseHelper db = DatabaseHelper.getInstance(this);
            if (newState) {
                db.addFavorite(destination.getId());
                Toast.makeText(this, destination.getName() + " " + getString(R.string.added_to_favorites), Toast.LENGTH_SHORT).show();
            } else {
                db.removeFavorite(destination.getId());
                Toast.makeText(this, destination.getName() + " " + getString(R.string.removed_from_favorites), Toast.LENGTH_SHORT).show();
            }
            updateFavoriteButton(newState);
        });

        btnShare.setOnClickListener(v -> {
            String shareBody = "Discover " + destination.getName() + " in " + destination.getGovernorate() + ", Tunisia!\n\n"
                    + destination.getShortDescription() + "\n\nCoordinates: "
                    + destination.getLatitude() + ", " + destination.getLongitude()
                    + "\n\nShared via TunisGuide 🇹🇳";
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, destination.getName() + " - TunisGuide");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareBody);
            startActivity(Intent.createChooser(shareIntent, getString(R.string.share_destination)));
        });

        btnViewOnMap.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra(MainActivity.EXTRA_TARGET_TAB, R.id.navigation_map);
            intent.putExtra(MainActivity.EXTRA_MAP_DESTINATION_ID, destination.getId());
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });

        btnRefreshWeather.setOnClickListener(v -> fetchLiveWeather());
    }

    private void updateFavoriteButton(boolean isFavorite) {
        if (isFavorite) {
            btnFavorite.setImageResource(R.drawable.ic_favorite);
            btnFavorite.setColorFilter(getResources().getColor(R.color.heart_red));
        } else {
            btnFavorite.setImageResource(R.drawable.ic_favorite_border);
            btnFavorite.setColorFilter(getResources().getColor(R.color.text_muted));
        }
    }

    private void fetchLiveWeather() {
        pbWeather.setVisibility(View.VISIBLE);
        layoutWeatherContent.setVisibility(View.GONE);
        tvWeatherError.setVisibility(View.GONE);

        RetrofitClient.getWeatherService()
                .getForecastWithCurrent(destination.getLatitude(), destination.getLongitude(),
                        "temperature_2m,relative_humidity_2m,weather_code,wind_speed_10m",
                        true, "relativehumidity_2m")
                .enqueue(new Callback<WeatherResponse>() {
                    @Override
                    public void onResponse(Call<WeatherResponse> call, Response<WeatherResponse> response) {
                        pbWeather.setVisibility(View.GONE);
                        if (response.isSuccessful() && response.body() != null && response.body().getCurrentWeather() != null) {
                            WeatherResponse weather = response.body();
                            CurrentWeather current = weather.getCurrentWeather();

                            tvWeatherTemp.setText(String.format(Locale.US, "%.1f°C", current.getTemperature()));
                            tvWeatherCondition.setText(current.getWeatherDescription());
                            tvWeatherHumidity.setText(String.format(Locale.US, "%s: %.0f%%", getString(R.string.humidity), weather.getCurrentHumidity()));
                            tvWeatherWind.setText(String.format(Locale.US, "%s: %.1f km/h", getString(R.string.wind_speed), current.getWindspeed()));

                            layoutWeatherContent.setVisibility(View.VISIBLE);
                        } else {
                            tvWeatherError.setText(R.string.weather_error);
                            tvWeatherError.setVisibility(View.VISIBLE);
                        }
                    }

                    @Override
                    public void onFailure(Call<WeatherResponse> call, Throwable t) {
                        pbWeather.setVisibility(View.GONE);
                        tvWeatherError.setText("Weather service offline (Tap to retry)");
                        tvWeatherError.setVisibility(View.VISIBLE);
                    }
                });
    }
}
