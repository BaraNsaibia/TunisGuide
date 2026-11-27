package com.tunisguide.data;

import android.content.Context;
import com.tunisguide.R;
import com.tunisguide.database.DatabaseHelper;
import com.tunisguide.models.Destination;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class DestinationRepository {
    private static DestinationRepository instance;
    private final List<Destination> allDestinations = new ArrayList<>();

    public static synchronized DestinationRepository getInstance() {
        if (instance == null) {
            instance = new DestinationRepository();
        }
        return instance;
    }

    private DestinationRepository() {
        initData();
    }

    private void initData() {
        allDestinations.add(new Destination(
                1,
                "Sidi Bou Said",
                "Tunis",
                "Culture",
                R.drawable.sidi_bou_said,
                "sidi_bou_said",
                "Picturesque cliff-top village with iconic white-and-blue architecture.",
                "Perched high atop a steep promontory overlooking the Gulf of Tunis, Sidi Bou Saïd is world-renowned for its brilliant whitewashed houses, cobalt blue shutters, and winding cobblestone alleys lined with vibrant bougainvillea. Named after the Sufi saint Abu Said al-Baji, the village has inspired renowned artists including Paul Klee, August Macke, and Henri Matisse.",
                "Originally a ribat and defensive fort established during the Hafsid dynasty, it evolved into a sacred pilgrimage site in the 13th century. By the 1920s, Baron Rodolphe d'Erlanger spearheaded architectural preservation regulations, cementing its legendary Mediterranean color scheme.",
                Arrays.asList("Café des Délices", "Ennejma Ezzahra Palace", "Dar El Annabi Heritage House", "Artisan Souk", "Marina Sidi Bou Said"),
                36.8700, 10.3417,
                4.9f, 2180,
                true, true
        ));

        allDestinations.add(new Destination(
                2,
                "El Jem Amphitheatre",
                "Mahdia",
                "Historical",
                R.drawable.el_jem,
                "el_jem",
                "One of the best-preserved and largest Roman amphitheatres in the world.",
                "Rising dramatically from the central Tunisian plain, the Colosseum of Thysdrus at El Jem is a UNESCO World Heritage marvel. Built entirely of freestanding stone blocks without foundations, it once accommodated over 35,000 spectators for gladiatorial contests and theatrical performances.",
                "Constructed around 238 AD under proconsul Gordian I, this monumental arena stands as a testament to the supreme wealth of Roman North Africa during the olive oil export boom, rivalling Rome's Colosseum in architectural splendor.",
                Arrays.asList("Underground Gladiatorial Chambers", "Upper Tier Panorama", "El Jem Archaeological Museum", "Roman Villa Mosaics", "Annual Classical Symphony Festival"),
                35.2964, 10.7069,
                4.8f, 1850,
                false, true
        ));

        allDestinations.add(new Destination(
                3,
                "Sahara Desert / Douz",
                "Kebili",
                "Desert",
                R.drawable.sahara_douz,
                "sahara_douz",
                "The ultimate gateway to the Grand Erg Oriental and towering sand dunes.",
                "Known as the Gateway to the Sahara, Douz offers awe-inspiring expanses of golden rippling dunes, breathtaking desert sunsets, and authentic nomadic Bedouin traditions. Travelers embark on camel treks and 4x4 expeditions into the immense sea of sand stretching southward into the Grand Erg Oriental.",
                "Douz was historically a vital stop for trans-Saharan camel caravans trading dates, spices, and textiles. Every winter, it hosts the International Festival of the Sahara, celebrating nomadic poetry, camel races, and equestrian prowess.",
                Arrays.asList("Grand Erg Oriental Dunes", "Sunset Camel Treks", "Sahara Museum of Douz", "Oasis Palm Groves", "Nomadic Tent Camps"),
                33.4663, 9.0203,
                4.9f, 1620,
                false, true
        ));

        allDestinations.add(new Destination(
                4,
                "Djerba Island",
                "Medenine",
                "Beaches",
                R.drawable.djerba,
                "djerba",
                "Enchanting Mediterranean island with turquoise beaches and ancient heritage.",
                "Djerba, celebrated in Homer's Odyssey as the mythical Island of the Lotus-Eaters, charms visitors with palm-fringed coastlines, pristine Mediterranean beaches, and whitewashed menzels. It is also home to a centuries-old Jewish community and vibrant artistic street murals in Djerbahood.",
                "Continuously inhabited for millennia by Berbers, Phoenicians, Romans, and Arabs, Djerba preserves the ancient El Ghriba Synagogue, dating back over 2,000 years, alongside fortified mosques designed to repel pirate raids.",
                Arrays.asList("Sidi Mahrez Beach", "El Ghriba Synagogue", "Djerbahood Open-Air Museum", "Houmt Souk Fish Market", "Borj El Kebir Fortress"),
                33.8075, 10.8451,
                4.8f, 2340,
                true, true
        ));

        allDestinations.add(new Destination(
                5,
                "Great Mosque of Kairouan",
                "Kairouan",
                "Historical",
                R.drawable.kairouan,
                "kairouan",
                "The fourth holiest city in Islam and a masterpiece of Islamic architecture.",
                "Founded in 670 AD, Kairouan is revered as one of the spiritual capitals of the Islamic world. The Great Mosque of Sidi Uqba features a sprawling marble courtyard, an iconic three-tiered minaret, and a prayer hall supported by over 400 ancient Roman and Byzantine columns.",
                "Established by the Arab general Uqba ibn Nafi as the first Muslim military outpost in the Maghreb, Kairouan became the intellectual and artistic hub of North Africa under the Aghlabid dynasty in the 9th century.",
                Arrays.asList("Great Mosque Prayer Hall", "Aghlabid Water Basins", "Mausoleum of Sidi Sahab (Barber)", "Historic Medina Souks", "Kairouan Traditional Rug Weaving"),
                35.6817, 10.1039,
                4.8f, 1420,
                false, true
        ));

        allDestinations.add(new Destination(
                6,
                "Archaeological Site of Carthage",
                "Tunis",
                "Historical",
                R.drawable.carthage,
                "carthage",
                "Legendary Phoenician metropolis and mighty rival of Imperial Rome.",
                "Spanning the Byrsa Hill and the coastal shores of the Gulf of Tunis, Carthage was once the maritime superpower of the Mediterranean. Visitors can explore the monumental Baths of Antoninus, the Tophet sanctuary, Punic residential quarters, and the Carthage National Museum.",
                "Founded in 814 BC by Queen Dido of Tyre, Carthage became the heart of the Punic Empire and the birthplace of Hannibal Barca. After the Punic Wars, Rome rebuilt Carthage into one of the grandest capitals of the Roman Empire.",
                Arrays.asList("Baths of Antoninus Pius", "Byrsa Hill Acropolis", "Punic Ports of Carthage", "Roman Amphitheatre", "Carthage National Museum"),
                36.8529, 10.3236,
                4.7f, 1980,
                true, true
        ));

        allDestinations.add(new Destination(
                7,
                "Hammamet",
                "Nabeul",
                "Beaches",
                R.drawable.hammamet,
                "hammamet",
                "Tunisia's premier resort town with golden beaches and 15th-century Kasbah.",
                "Nestled on the southeastern coast of Cap Bon, Hammamet is famed for its lush jasmine gardens, endless golden sand beaches, and historic 15th-century maritime fortress. The walled medina overlooks crystal azure waters, offering charming artisan shops and seaside cafés.",
                "Originally a Punic and Roman settlement named Pupput, Hammamet was fortified by the Hafsids in the 15th century. In the 20th century, cultural figures like Georges Sebastian and Sophia Loren embraced its coastal tranquility.",
                Arrays.asList("Hammamet Medina & Kasbah", "Yasmine Hammamet Marina", "International Cultural Center (Dar Sebastian)", "Pupput Roman Ruins", "Jasmine Promenade Beach"),
                36.4000, 10.6167,
                4.7f, 1750,
                false, true
        ));

        allDestinations.add(new Destination(
                8,
                "Tozeur Oasis & Medina",
                "Tozeur",
                "Desert",
                R.drawable.tozeur,
                "tozeur",
                "Dramatic desert oasis famous for distinctive brick architecture and palm groves.",
                "Tozeur is a breathtaking desert sanctuary featuring an immense palm grove fed by hundreds of natural springs. The historic Ouled El Hadef quarter showcases remarkable yellow-brick geometric facades that create mesmerizing shadow patterns in the desert light.",
                "A vital junction for prehistoric Sahara trade routes, Tozeur was developed in the 13th century under mathematician Ibn Chabbat, who designed an ingenious water distribution system that still irrigates hundreds of thousands of date palms today.",
                Arrays.asList("Ouled El Hadef Quarter", "Tozeur Palmeraie (200,000 Palms)", "Chott El Jerid Salt Lake", "Star Wars Ong Jmel Movie Sets", "Eden Palm Date Museum"),
                33.9197, 8.1336,
                4.8f, 1530,
                false, true
        ));

        allDestinations.add(new Destination(
                9,
                "Matmata Troglodyte Village",
                "Gabes",
                "Culture",
                R.drawable.matmata,
                "matmata",
                "Unique underground cave dwellings carved deep into the sandstone hills.",
                "Matmata is famous for its subterranean troglodyte homes, excavated deep into the soft sandstone earth to escape the scorching heat of the Saharan sun. Each dwelling consists of a large open-air central courtyard with cave rooms carved into the perimeter walls.",
                "The indigenous Amazigh (Berber) tribes created these hidden subterranean settlements centuries ago to evade invaders while regulating living temperatures naturally. Matmata gained global stardom as Luke Skywalker's childhood home in Star Wars.",
                Arrays.asList("Hotel Sidi Driss (Lars Homestead)", "Underground Berber Courtyard Homes", "Matmata Museum of Traditions", "Sandstone Ridge Panoramas", "Traditional Olive Oil Press"),
                33.5428, 9.9678,
                4.7f, 1490,
                false, false
        ));

        allDestinations.add(new Destination(
                10,
                "Ichkeul National Park",
                "Bizerte",
                "Nature",
                R.drawable.ichkeul,
                "ichkeul",
                "UNESCO Biosphere Reserve and critical bird haven with freshwater lake and mountain.",
                "Ichkeul National Park is a crucial Mediterranean wetland sanctuary encompassing Lake Ichkeul and the rugged limestone Mount Ichkeul (511m). In winter, hundreds of thousands of migratory waterfowl, including pink flamingos, storks, and rare greylag geese, gather on the lake.",
                "Designated as a UNESCO World Heritage site and Ramsar wetland, Ichkeul represents the last surviving link in a historic chain of freshwater lakes that once spanned all of North Africa.",
                Arrays.asList("Lake Ichkeul Wetland Boardwalk", "Mount Ichkeul Hiking Trails", "Ichkeul Ecomuseum", "Thermal Sulfur Springs", "Flamingo & Waterfowl Birdwatching"),
                37.1650, 9.6642,
                4.6f, 920,
                false, false
        ));

        allDestinations.add(new Destination(
                11,
                "Bizerte Old Port & Kasbah",
                "Bizerte",
                "Beaches",
                R.drawable.bizerte,
                "bizerte",
                "Atmospheric northernmost maritime city of Africa with picturesque quays.",
                "Bizerte is Africa's northernmost city, centered on an enchanting canal-side Old Port (Vieux Port) filled with painted wooden fishing vessels and guarded by massive 17th-century ramparts and the imposing Kasbah.",
                "Founded in 1100 BC by Phoenicians from Tyre, Bizerte has long been recognized as a strategic Mediterranean naval fortress. The Ottoman Kasbah and Ksiba ramparts offer striking panoramic views across the Mediterranean gateway.",
                Arrays.asList("Vieux Port (Old Harbor) Waterfront", "The Kasbah & Oceanographic Museum", "Fort Ksiba", "Sandy Cap Blanc (Africa's Northernmost Tip)", "Medina Covered Souks"),
                37.2744, 9.8739,
                4.7f, 1310,
                false, false
        ));

        allDestinations.add(new Destination(
                12,
                "Ribat of Monastir",
                "Monastir",
                "Historical",
                R.drawable.monastir,
                "monastir",
                "Magnificent 8th-century Islamic fortress overlooking the Mediterranean sea.",
                "Standing proudly on the Monastir seafront, the Ribat is one of the oldest and grandest Islamic defensive fortresses in North Africa. Visitors can climb its spiraling Nador watchtower for sweeping vistas over the sapphire Mediterranean and the Mausoleum of Habib Bourguiba.",
                "Constructed in 796 AD by the Abbasid governor Harthama ibn A'yan to defend against Byzantine naval incursions, the fortress was later expanded into a spiritual retreat where warrior-monks studied religious sciences.",
                Arrays.asList("Nador Spiral Watchtower", "Islamic Art Museum inside Prayer Hall", "Habib Bourguiba Mausoleum", "Monastir Marina & Promenade", "Outer Fortification Ramparts"),
                35.7767, 10.8328,
                4.8f, 1680,
                false, true
        ));

        allDestinations.add(new Destination(
                13,
                "Majen Smewi",
                "Sidi Bouzid",
                "Historical",
                R.drawable.majen_smewi,
                "majen_smewi",
                "Historic stepped rainwater basin and traditional hydraulic heritage in Sidi Ali Ben Aoun.",
                "Majen Smewi (الماجل السماوي) is an authentic historical hydraulic basin situated in the delegacy of Sidi Ali Ben Aoun within the governorate of Sidi Bouzid. Featuring distinctive tiered circular stone walls and a descending staircase, this monumental reservoir represents centuries of ingenious central Tunisian water conservation, designed to capture seasonal runoff from surrounding steppe hills to sustain communities, travelers, and livestock in an arid climate.",
                "In the arid central plains of Tunisia, water catchment architectures—known as 'Majen'—date back to Roman and early Islamic hydraulic traditions, notably echoing the engineering mastery of the Aghlabid water reservoirs. Majen Smewi stands as a testament to the ancestral ingenuity of Sidi Ali Ben Aoun, preserving an essential communal lifeline and an intriguing monument of regional historical craftsmanship.",
                Arrays.asList("Stepped Stone Cistern Architecture", "Rainwater Catchment Engineering", "Sidi Ali Ben Aoun Cultural Heritage", "Steppe Landscape Panoramas", "Traditional Hydraulic Heritage"),
                34.8580, 9.1250,
                4.8f, 850,
                false, true
        ));
    }

    public List<Destination> getAllDestinations(Context context) {
        syncFavorites(context);
        return new ArrayList<>(allDestinations);
    }

    public Destination getDestinationById(Context context, int id) {
        syncFavorites(context);
        for (Destination d : allDestinations) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }

    public List<Destination> getFeaturedDestinations(Context context) {
        syncFavorites(context);
        List<Destination> list = new ArrayList<>();
        for (Destination d : allDestinations) {
            if (d.isFeatured()) list.add(d);
        }
        return list;
    }

    public Destination getPrimaryFeatured(Context context) {
        List<Destination> featured = getFeaturedDestinations(context);
        return featured.isEmpty() ? allDestinations.get(0) : featured.get(0);
    }

    public List<Destination> getPopularDestinations(Context context) {
        syncFavorites(context);
        List<Destination> list = new ArrayList<>();
        for (Destination d : allDestinations) {
            if (d.isPopular()) list.add(d);
        }
        return list;
    }

    public List<Destination> getFavoriteDestinations(Context context) {
        syncFavorites(context);
        List<Destination> list = new ArrayList<>();
        for (Destination d : allDestinations) {
            if (d.isFavorite()) list.add(d);
        }
        return list;
    }

    public List<Destination> filterDestinations(Context context, String query, String category, String governorate) {
        syncFavorites(context);
        List<Destination> filtered = new ArrayList<>();
        for (Destination d : allDestinations) {
            boolean matchesCategory = (category == null || category.equalsIgnoreCase("All") ||
                    d.getCategory().equalsIgnoreCase(category) ||
                    (category.equalsIgnoreCase("Historical Places") && d.getCategory().equalsIgnoreCase("Historical")) ||
                    (category.equalsIgnoreCase("Historical") && d.getCategory().equalsIgnoreCase("Historical Places")));
            boolean matchesGov = (governorate == null || governorate.equalsIgnoreCase("All") || governorate.equalsIgnoreCase("All Governorates") || d.getGovernorate().equalsIgnoreCase(governorate));
            boolean matchesQuery = true;
            if (query != null && !query.trim().isEmpty()) {
                String q = query.trim().toLowerCase();
                matchesQuery = d.getName().toLowerCase().contains(q) ||
                        d.getGovernorate().toLowerCase().contains(q) ||
                        d.getCategory().toLowerCase().contains(q) ||
                        d.getShortDescription().toLowerCase().contains(q);
            }
            if (matchesCategory && matchesGov && matchesQuery) {
                filtered.add(d);
            }
        }
        return filtered;
    }

    public List<String> getAllGovernorates() {
        List<String> govs = new ArrayList<>();
        govs.add("All Governorates");
        for (Destination d : allDestinations) {
            if (!govs.contains(d.getGovernorate())) {
                govs.add(d.getGovernorate());
            }
        }
        Collections.sort(govs.subList(1, govs.size()));
        return govs;
    }

    private void syncFavorites(Context context) {
        if (context == null) return;
        DatabaseHelper db = DatabaseHelper.getInstance(context);
        Set<Integer> favIds = db.getFavoriteIds();
        for (Destination d : allDestinations) {
            d.setFavorite(favIds.contains(d.getId()));
            d.setUserRating(db.getRating(d.getId()));
        }
    }
}
