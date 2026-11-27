package com.tunisguide;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import com.tunisguide.api.CurrentData;
import com.tunisguide.api.CurrentWeather;
import com.tunisguide.api.WeatherResponse;
import com.tunisguide.data.DestinationRepository;
import com.tunisguide.models.Destination;

import org.junit.Before;
import org.junit.Test;

import java.util.List;

public class DestinationRepositoryTest {

    private DestinationRepository repository;

    @Before
    public void setUp() {
        repository = DestinationRepository.getInstance();
    }

    @Test
    public void testDestinationCount() {
        List<Destination> all = repository.getAllDestinations(null);
        assertNotNull(all);
        assertTrue("Destination count should be at least 12", all.size() >= 12);
    }

    @Test
    public void testCoordinatesValidity() {
        List<Destination> all = repository.getAllDestinations(null);
        for (Destination d : all) {
            assertTrue("Latitude within Tunisia bounds: " + d.getName(), d.getLatitude() >= 30.0 && d.getLatitude() <= 38.0);
            assertTrue("Longitude within Tunisia bounds: " + d.getName(), d.getLongitude() >= 7.0 && d.getLongitude() <= 12.0);
            assertTrue("Rating should be between 1 and 5: " + d.getName(), d.getRating() >= 1.0f && d.getRating() <= 5.0f);
            assertNotNull("Description not null: " + d.getName(), d.getFullDescription());
            assertNotNull("Historical overview not null: " + d.getName(), d.getHistoricalOverview());
            assertFalse("Attractions not empty: " + d.getName(), d.getAttractions().isEmpty());
        }
    }

    @Test
    public void testFilterByCategory() {
        List<Destination> historical = repository.filterDestinations(null, null, "Historical", null);
        assertNotNull(historical);
        assertFalse(historical.isEmpty());
        for (Destination d : historical) {
            assertEquals("Historical", d.getCategory());
        }

        // Test "Historical Places" category alias matching
        List<Destination> historicalPlaces = repository.filterDestinations(null, null, "Historical Places", null);
        assertNotNull(historicalPlaces);
        assertEquals(historical.size(), historicalPlaces.size());

        List<Destination> desert = repository.filterDestinations(null, null, "Desert", null);
        assertNotNull(desert);
        assertFalse(desert.isEmpty());
        for (Destination d : desert) {
            assertEquals("Desert", d.getCategory());
        }
    }

    @Test
    public void testSearchQuery() {
        List<Destination> results = repository.filterDestinations(null, "Carthage", "All", null);
        assertEquals(1, results.size());
        assertEquals("Archaeological Site of Carthage", results.get(0).getName());
    }

    @Test
    public void testWeatherCodeInterpretation() {
        assertEquals("Clear Sky", new CurrentWeather(25.0, 10.0, 180, 0, 1, "2026-11-24T12:00").getWeatherDescription());
        assertEquals("Mainly Clear", new CurrentWeather(25.0, 10.0, 180, 1, 1, "2026-11-24T12:00").getWeatherDescription());
        assertEquals("Partly Cloudy", new CurrentWeather(25.0, 10.0, 180, 2, 1, "2026-11-24T12:00").getWeatherDescription());
        assertEquals("Overcast", new CurrentWeather(25.0, 10.0, 180, 3, 1, "2026-11-24T12:00").getWeatherDescription());
        assertEquals("Foggy", new CurrentWeather(25.0, 10.0, 180, 45, 1, "2026-11-24T12:00").getWeatherDescription());
        assertEquals("Drizzle", new CurrentWeather(25.0, 10.0, 180, 51, 1, "2026-11-24T12:00").getWeatherDescription());
        assertEquals("Rain Showers", new CurrentWeather(25.0, 10.0, 180, 61, 1, "2026-11-24T12:00").getWeatherDescription());
        assertEquals("Snow Fall", new CurrentWeather(25.0, 10.0, 180, 71, 1, "2026-11-24T12:00").getWeatherDescription());
        assertEquals("Thunderstorm", new CurrentWeather(25.0, 10.0, 180, 95, 1, "2026-11-24T12:00").getWeatherDescription());
        assertEquals("Pleasant", new CurrentWeather(25.0, 10.0, 180, 999, 1, "2026-11-24T12:00").getWeatherDescription());
    }

    @Test
    public void testLiveHumidityResolution() {
        // Test resolution using current block
        CurrentData currentData = new CurrentData("2026-11-24T15:15", 22.5, 48.0, 0, 12.0);
        WeatherResponse respWithCurrent = new WeatherResponse(currentData, null, null);
        assertEquals(48.0, respWithCurrent.getCurrentHumidity(), 0.01);

        // Test fallback to default if all null
        WeatherResponse emptyResp = new WeatherResponse();
        assertEquals(55.0, emptyResp.getCurrentHumidity(), 0.01);
    }

    @Test
    public void testGetAllGovernorates() {
        List<String> govs = repository.getAllGovernorates();
        assertNotNull(govs);
        assertTrue(govs.size() > 5);
        assertEquals("All Governorates", govs.get(0));
        assertTrue(govs.contains("Tunis"));
        assertTrue(govs.contains("Mahdia"));
        assertTrue(govs.contains("Kebili"));
    }

    @Test
    public void testUserRatingFunctionality() {
        Destination dest = repository.getAllDestinations(null).get(0);
        assertNotNull(dest);
        assertFalse(dest.hasUserRated());
        assertEquals(0f, dest.getUserRating(), 0.01);
        float originalRating = dest.getRating();
        int originalReviews = dest.getReviewCount();

        // Simulate user rating 5.0
        dest.setUserRating(5.0f);
        assertTrue(dest.hasUserRated());
        assertEquals(5.0f, dest.getUserRating(), 0.01);
        assertEquals(originalReviews + 1, dest.getEffectiveReviewCount());
        assertTrue(dest.getEffectiveRating() >= originalRating);

        // Reset rating
        dest.setUserRating(0f);
        assertFalse(dest.hasUserRated());
        assertEquals(originalReviews, dest.getEffectiveReviewCount());
    }
}
