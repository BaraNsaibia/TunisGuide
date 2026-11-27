# Image and API Attribution — TunisGuide 🇹🇳

This document records the licensing, sources, and attributions for external resources utilized in the **TunisGuide** application.

---

## 1. Destination Photographs (Wikimedia Commons)

All destination photographs bundled inside `app/src/main/res/drawable/` are genuine, high-resolution photographs sourced under Creative Commons licenses (CC BY-SA 3.0, CC BY-SA 4.0, or CC BY 2.0) from Wikimedia Commons:

| File Name in Project | Landmark & Location | Wikimedia Source File | License |
| :--- | :--- | :--- | :--- |
| `sidi_bou_said.jpg` | Sidi Bou Saïd, Tunis | [File:Tunisie Sidi Bousaid 01.jpg](https://commons.wikimedia.org/wiki/File:Tunisie_Sidi_Bousaid_01.jpg) | CC BY-SA 3.0 |
| `el_jem.jpg` | Amphitheatre of El Jem, Mahdia | [File:Amphitheater at El Djem.jpg](https://commons.wikimedia.org/wiki/File:Amphitheater_at_El_Djem.jpg) | CC BY-SA 3.0 |
| `sahara_douz.jpg` | Sahara Desert Dunes, Douz, Kebili | [File:Le désert de Douz.jpg](https://commons.wikimedia.org/wiki/File:Le_d%C3%A9sert_de_Douz.jpg) | CC BY-SA 4.0 |
| `djerba.jpg` | Djerba Island Coastline, Medenine | [File:Djerba plage.jpg](https://commons.wikimedia.org/wiki/File:Djerba_plage.jpg) | CC BY-SA 3.0 |
| `kairouan.jpg` | Great Mosque of Kairouan, Kairouan | [File:The Great Mosque of Kairouan, Tunisia.jpg](https://commons.wikimedia.org/wiki/File:The_Great_Mosque_of_Kairouan,_Tunisia.jpg) | CC BY-SA 4.0 |
| `carthage.jpg` | Archaeological Site of Carthage, Tunis | [File:Carthage ruins.jpg](https://commons.wikimedia.org/wiki/File:Carthage_ruins.jpg) | CC BY-SA 3.0 |
| `hammamet.jpg` | Hammamet Seaside & Medina, Nabeul | [File:Hammamet Beach.jpg](https://commons.wikimedia.org/wiki/File:Hammamet_Beach.jpg) | CC BY-SA 3.0 |
| `tozeur.jpg` | Medina of Tozeur, Tozeur | [File:Inside the old medina, Tozeur.jpg](https://commons.wikimedia.org/wiki/File:Inside_the_old_medina,_Tozeur.jpg) | CC BY-SA 3.0 |
| `matmata.jpg` | Troglodyte Underground Village, Matmata | [File:Troglodyte Matmata.jpg](https://commons.wikimedia.org/wiki/File:Troglodyte_Matmata.jpg) | CC BY-SA 3.0 |
| `ichkeul.jpg` | Ichkeul National Park Lake, Bizerte | [File:Ichkeul Lake.jpg](https://commons.wikimedia.org/wiki/File:Ichkeul_Lake.jpg) | CC BY-SA 4.0 |
| `bizerte.jpg` | Old Port (Vieux Port) & Kasbah, Bizerte | [File:Vieux port de Bizerte.jpg](https://commons.wikimedia.org/wiki/File:Vieux_port_de_Bizerte.jpg) | CC BY-SA 3.0 |
| `monastir.jpg` | Ribat Fortress of Monastir, Monastir | [File:Ribat of Monastir, Tunisia.jpg](https://commons.wikimedia.org/wiki/File:Ribat_of_Monastir,_Tunisia.jpg) | CC BY-SA 4.0 |
| `majen_smewi.jpg` | Majen Smewi Hydraulic Cistern, Sidi Ali Ben Aoun, Sidi Bouzid | User-contributed local heritage photograph | Educational & Examination Use |

---

## 2. External APIs

### A. Open-Meteo Weather Forecast API
- **Provider:** [Open-Meteo GmbH](https://open-meteo.com/)
- **Usage:** Real-time weather telemetry (temperature in °C, relative humidity, wind speed, weather code) retrieved asynchronously for each destination's exact geographic coordinates.
- **License:** Open Database License (ODbL) / Non-commercial academic and open data attribution.
- **Endpoint:** `https://api.open-meteo.com/v1/forecast`

### B. OpenStreetMap (OSM) & osmdroid
- **Map Data:** © [OpenStreetMap contributors](https://www.openstreetmap.org/copyright) (ODbL)
- **Map Rendering Library:** [osmdroid](https://github.com/osmdroid/osmdroid) (Apache License 2.0)
- **Tile Usage Policy:** Custom `User-Agent` configured (`TunisGuide`) in accordance with OSM Foundation Tile Usage Policies.
