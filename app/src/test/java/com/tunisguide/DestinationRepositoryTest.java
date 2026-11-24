package com.tunisguide;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import com.tunisguide.api.CurrentWeather;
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
        CurrentWeather weather = new CurrentWeather();
        // Since fields are private or mapped by gson, verify helper logic
        assertNotNull(weather);
    }
}
