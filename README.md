# TunisGuide 🇹🇳 — Premium Android Tourism Application

[![Java](https://img.shields.io/badge/Language-Java_11%2F21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com)
[![Android](https://img.shields.io/badge/Platform-Android_SDK_36-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com)
[![Gradle](https://img.shields.io/badge/Gradle-9.4.1-02303A?style=for-the-badge&logo=gradle&logoColor=white)](https://gradle.org)
[![Retrofit](https://img.shields.io/badge/API-Open--Meteo_%26_OSM-0288D1?style=for-the-badge)](https://open-meteo.com)

> **"Discover Tunisia, One Destination at a Time."**

**TunisGuide** is a native Android travel and tourism application developed for discovering the rich archaeological heritage, Mediterranean coastline, Saharan dunes, and cultural landmarks of Tunisia.

Designed as an individual **University Practical Examination Project**, the application adheres to strict architectural criteria:
- **100% Java** (No Kotlin).
- **100% XML Layouts** (No Jetpack Compose).
- **SQLite Local Persistence** for saved places (`favorites`) and interactive 5-star user ratings (`ratings`).
- **Retrofit 2 + Gson** for asynchronous live external weather telemetry via the **Open-Meteo API**.
- **Interactive OpenStreetMap** integration powered by **osmdroid**.
- **High-resolution genuine photographs** of 13 iconic Tunisian destinations bundled locally.

---

## 📸 Application Screenshots

| Home Dashboard | Explore & Filter | Real-time Search |
| :---: | :---: | :---: |
| ![Home Screen](screenshots/01_home_screen.png) | ![Explore Screen](screenshots/02_explore_screen.png) | ![Search & Filter](screenshots/03_search_filter.png) |

| Destination Details | Live Weather & History | Interactive Map (OSM) |
| :---: | :---: | :---: |
| ![Destination Details](screenshots/04_destination_details.png) | ![Live Weather & History](screenshots/05_details_weather_history.png) | ![Interactive Map](screenshots/06_interactive_map.png) |

| Saved Favorites (SQLite) | Profile & Preferences |
| :---: | :---: |
| ![Saved Favorites](screenshots/07_favorites_persistence.png) | ![Profile & Settings](screenshots/08_profile_settings.png) |

---

## 🎨 Design Identity & Visual Direction

The visual identity is inspired by international travel platforms (Airbnb, Booking.com, Tripadvisor), customized for the Tunisian heritage aesthetic:

- **Primary Brand:** Deep Mediterranean Blue (`#164E63`) — represents the Mediterranean Sea and traditional ceramic doors.
- **Secondary:** Turquoise (`#2A9D8F`) — reflects coastal waters and nature reserves.
- **Accent:** Warm Sand (`#E9C89B`) — evokes the Sahara dunes of Douz and Roman limestone amphitheaters.
- **Background:** Warm Off-White (`#F8F7F2`) — gentle, clean background offering contrast.
- **Cards & Elevation:** 18dp–22dp rounded Material cards with subtle elevations and shadows.
- **Icons:** 100% crisp Material vector drawables (no raw emojis replacing UI elements).

---

## 🏛️ Bundled Tunisian Tourist Destinations

The application features 12 verified Tunisian destinations with detailed historical backgrounds, real coordinates, review ratings, attractions, and local high-resolution photographs:

1. **Sidi Bou Said** (*Tunis*) — Picturesque cliff-top village with iconic whitewashed walls, cobalt blue shutters, and Café des Délices.
2. **El Jem Amphitheatre** (*Mahdia*) — Colossal 3rd-century Roman amphitheatre (Colosseum of Thysdrus) seating 35,000 spectators.
3. **Sahara Desert / Douz** (*Kebili*) — The gateway to the Grand Erg Oriental and towering golden desert dunes.
4. **Djerba Island** (*Medenine*) — Mythical lotus-eaters island with turquoise beaches, El Ghriba Synagogue, and Djerbahood.
5. **Great Mosque of Kairouan** (*Kairouan*) — Founded in 670 AD, the spiritual heart of the Maghreb with a 3-tier minaret and 400 antique columns.
6. **Archaeological Site of Carthage** (*Tunis*) — UNESCO World Heritage ruins of the Punic capital and Antonine Roman baths.
7. **Hammamet** (*Nabeul*) — Coastal resort paradise featuring golden beaches, jasmine gardens, and a 15th-century fortified Kasbah.
8. **Tozeur Oasis & Medina** (*Tozeur*) — Palatial palm grove of 200,000 date palms and distinct yellow-brick geometric medina facades.
9. **Matmata Troglodyte Village** (*Gabes*) — Unique subterranean Berber dwellings carved into sandstone (Star Wars Lars Homestead).
10. **Ichkeul National Park** (*Bizerte*) — UNESCO Biosphere lake and mountain haven for migratory pink flamingos and waterbirds.
11. **Bizerte Old Port & Kasbah** (*Bizerte*) — Africa's northernmost historic canal port with painted fishing boats and Ottoman ramparts.
12. **Ribat of Monastir** (*Monastir*) — 8th-century Islamic coastal fortress with a soaring spiral watchtower overlooking the sea.
13. **Majen Smewi** (*Sidi Bouzid / Sidi Ali Ben Aoun*) — Historic stepped rainwater basin and traditional hydraulic engineering heritage in Sidi Ali Ben Aoun.

*(Full image attribution and licensing recorded in [ATTRIBUTION.md](ATTRIBUTION.md)).*

---

## ⚡ Technical Architecture

The application follows a clean, decoupled MVC/Repository pattern designed for clarity and maintainability:

```
app/src/main/java/com/tunisguide/
├── activities/
│   ├── SplashActivity.java           # Animated brand introduction
│   ├── MainActivity.java             # Main dashboard hosting BottomNavigationView & fragments
│   └── DestinationDetailActivity.java# Rich destination view with live weather API & 5-star rating
├── fragments/
│   ├── HomeFragment.java             # Featured hero card, popular carousel, category chips
│   ├── ExploreFragment.java          # Real-time search, governorate & category filters, sorting
│   ├── MapFragment.java              # Interactive OpenStreetMap with markers & preview card
│   ├── FavoritesFragment.java        # SQLite-backed saved places with empty state
│   └── ProfileFragment.java          # Travel stats (destinations, saved, rated), language selector
├── adapters/
│   ├── CategoryAdapter.java          # Horizontal filter chips adapter
│   ├── DestinationCardAdapter.java   # Vertical destination card list adapter
│   └── DestinationPopularAdapter.java# Horizontal popular carousel card adapter
├── models/
│   └── Destination.java              # Serializable POJO for tourist destinations
├── database/
│   └── DatabaseHelper.java           # SQLiteOpenHelper (v2) for favorites & ratings persistence
├── api/
│   ├── CurrentWeather.java           # Gson model for current weather conditions
│   ├── HourlyData.java               # Gson model for relative humidity telemetry
│   ├── WeatherResponse.java          # Top-level Open-Meteo response model
│   ├── WeatherApiService.java        # Retrofit interface for forecast endpoints
│   └── RetrofitClient.java           # Thread-safe Singleton Retrofit client
└── data/
    └── DestinationRepository.java    # Central data repository with filtering and sorting logic
```

---

## 🌐 External API Integrations

### 1. Open-Meteo Weather Forecast API
- **Endpoint:** `https://api.open-meteo.com/v1/forecast`
- **Method:** `GET`
- **Parameters:**
  - `latitude`: Destination latitude (e.g. `36.8700` for Sidi Bou Said)
  - `longitude`: Destination longitude (e.g. `10.3417`)
  - `current_weather`: `true`
  - `hourly`: `relativehumidity_2m`
- **Features Handled:**
  - Asynchronous background execution with `enqueue()`.
  - Live temperature in Celsius (`°C`).
  - Weather condition translation from WMO weather codes (e.g., Clear Sky, Mainly Clear, Partly Cloudy, Rain).
  - Relative humidity percentage (`%`).
  - Wind speed (`km/h`).
  - Visual loading spinner, retry button on network timeout, and offline fallback.

### 2. OpenStreetMap (OSM) via osmdroid
- **Provider:** Mapnik tile source (`TileSourceFactory.MAPNIK`).
- **Features:**
  - Centered on Tunisia at `GeoPoint(34.80, 9.5375)` at zoom level `7.2`.
  - Markers dynamically plotted for all 12 destinations.
  - Category filter chips on top of the map to filter pins dynamically (e.g. showing only Desert or Historical).
  - Tap marker to reveal interactive bottom destination preview card with photo, rating, and "View Details" navigation.
  - Floating controls for Recenter, Zoom In (`+`), and Zoom Out (`-`).
  - Deep-link support: Tapping "Explore on Map" in destination details opens the map zoomed directly into that monument.

---

## 💾 Local Persistence (SQLite)

- **Database:** `tunisguide.db`
- **Table:** `favorites` (`destination_id INTEGER PRIMARY KEY, added_timestamp INTEGER NOT NULL`)
- **Operations:**
  - `addFavorite(id)`
  - `removeFavorite(id)`
  - `isFavorite(id)`
  - `getFavoriteIds()`
  - `getFavoriteCount()`
- Favorites synchronize instantly across Home, Explore, Details, Map, and Profile screens, and persist across application restarts.

---

## 🚀 How to Build and Run

### Prerequisites
- **Android Studio** (Ladybug / Meerkat or later)
- **Android SDK** with Platform `android-36` installed
- **Java JDK 17 or 21**
- Android Emulator or physical device (Android 7.0+ / API 24+)

### Build Steps

1. **Clone the repository:**
   ```bash
   git clone https://github.com/your-username/TunisGuide.git
   cd TunisGuide
   ```

2. **Run Unit Tests:**
   ```bash
   ./gradlew testDebugUnitTest
   ```

3. **Build the Debug APK:**
   ```bash
   ./gradlew assembleDebug
   ```
   The APK is generated at:
   `app/build/outputs/apk/debug/app-debug.apk`

4. **Install & Run on Connected Emulator:**
   ```bash
   ./gradlew installDebug
   adb shell am start -n com.tunisguide/.activities.SplashActivity
   ```

---

## 🧪 Verification & Quality Assurance

- **Unit Testing:** `DestinationRepositoryTest` verifies destination coordinates, boundary values, category filtering, search queries, and model integrity.
- **UI Responsiveness:** Verified on 1080x2400 (xhdpi/xxhdpi) screen with gesture navigation bar and modern edge-to-edge system insets.
- **Offline Resilience:** App operates smoothly offline with bundled photographs and graceful error states when network is disconnected.

---

## 📜 License & Academic Integrity

This project is created as an individual practical university examination submission.  
Destination imagery is licensed under Creative Commons by respective photographers (see [ATTRIBUTION.md](ATTRIBUTION.md)).
Open-Meteo weather data is provided by Open-Meteo under open-data terms.  
Map data © OpenStreetMap contributors.
