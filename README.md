# Android Lab Class Projects

This repository contains all **four Android lab projects** organized into separate, standalone Android Studio folders on `main`. Each folder has its own Gradle configuration, dependencies, manifest, layouts, and Java source files so it can be opened and run independently.

## Lab Parts

| Part | Folder | Description | Original Date |
| :--- | :--- | :--- | :--- |
| **Lab 1** | [`lab1_basic_ui`](lab1_basic_ui) | Basic Android user interface (`lab_demo.xml`) with `TextView`, `EditText`, `Button`, and `Toast` welcome message. | **2026-10-29** (see initial commit [`1c312a9`](https://github.com/gez-netizen/Android_lab_class/commit/1c312a9)) |
| **Lab 2** | [`lab2_internet_connectivity`](lab2_internet_connectivity) | Internet connectivity using `AsyncTask` and `HttpURLConnection` (`POST` request sending name & email to a remote PHP server and displaying the response). | **2026-12-03** |
| **Lab 3** | [`lab3_database_connectivity`](lab3_database_connectivity) | Local SQLite database connectivity (`SQLiteOpenHelper`) with full CRUD operations (`Insert`, `View All`, `Update`, `Delete`) and a `RecyclerView` list. | **2026-12-03** |
| **Lab 4** | [`lab4_mobile_map`](lab4_mobile_map) | Interactive mobile map powered by OpenStreetMap (`osmdroid`) with pan/zoom, preset location pins, tap-to-mark coordinates, and GPS My Location support. | **2026-12-03** |

---

## Note on Commit Dates

- **Lab 1** was originally committed on **October 29, 2026** (commit [`1c312a9`](https://github.com/gez-netizen/Android_lab_class/commit/1c312a9) in the repository commit history).
- **Labs 2, 3, and 4** were completed and committed on **December 3, 2026** (originally on separate branches).
- On **December 4, 2026** (commit [`2390fbd`](https://github.com/gez-netizen/Android_lab_class/commit/2390fbd)), all four labs were consolidated into separate folders under `main` for easier review. Because Git records a new timestamp when files are moved into a subfolder, the folder dates on GitHub's file view reflect the reorganization date rather than each lab's original commit date.

---

## How to Open & Run Any Lab

1. Clone the repository:
   ```bash
   git clone https://github.com/gez-netizen/Android_lab_class.git
   ```
2. In **Android Studio**, choose **File > Open** and select the specific lab folder you want to run (for example, `lab1_basic_ui`, `lab2_internet_connectivity`, `lab3_database_connectivity`, or `lab4_mobile_map`).
3. Wait for Gradle sync and click **Run** on a physical device or emulator.
