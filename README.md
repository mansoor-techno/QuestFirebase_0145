# QuestFirebase 0145 — Aplikasi Data Siswa (Firebase Firestore)

An Android app built with **Kotlin** and **Jetpack Compose** for managing student data (*Data Siswa*). The data is stored in **Firebase Cloud Firestore**. The app supports all CRUD operations:

| Operation | Screen | Firestore action |
|---|---|---|
| **Create** — add a student | `HalamanEntry` | `collection("siswa").document().set(...)` |
| **Read** — list all students | `HalamanHome` | `collection("siswa").get()` |
| **Read** — student detail | `HalamanDetail` | `whereEqualTo("id", id).get()` |
| **Update** — edit a student | `HalamanEdit` | `document(docId).set(...)` |
| **Delete** — remove a student | `HalamanDetail` (dialog) | `document(docId).delete()` |

## Tech stack

- Kotlin 2.4, Jetpack Compose, Material 3
- MVVM: `ViewModel` + Compose state
- Navigation Compose
- Firebase BOM 35 — Cloud Firestore and Analytics
- Kotlin Coroutines (`kotlinx-coroutines-play-services` for `await()`)

## Project structure

```
app/src/main/java/com/example/questfirebase0253/
├── MainActivity.kt
├── modeldata/
│   └── Siswa.kt                  # Siswa, DetailSiswa, UIStateSiswa + mappers
├── repositori/
│   ├── ContainerApp.kt           # ContainerApp, DefaultContainerApp, AplikasiDataSiswa
│   └── RepositorySiswa.kt        # RepositorySiswa + FirebaseRepositorySiswa
├── view/
│   ├── controllNavigasi/
│   │   └── PetaNavigasi.kt       # DataSiswaApp + NavHost
│   ├── route/
│   │   ├── DestinasiNavigasi.kt
│   │   ├── DestinasiHome.kt
│   │   ├── DestinasiEntry.kt
│   │   ├── DestinasiDetail.kt
│   │   └── DestinasiEdit.kt
│   ├── HalamanHome.kt
│   ├── HalamanEntry.kt
│   ├── HalamanDetail.kt
│   ├── HalamanEdit.kt
│   └── SiswaTopAppBar.kt
└── viewmodel/
    ├── HomeViewModel.kt
    ├── EntryViewModel.kt
    ├── DetailViewModel.kt
    ├── EditViewModel.kt
    └── PenyediaViewModel.kt
```

## Screenshots

All screenshots were taken from the app running on an Android emulator (Pixel 4a), connected to Firebase Firestore.

### 1. Home — no data yet
When the `siswa` collection is empty, the home screen shows a message telling the user to tap **+**.

<img src="screenshots/01_home_kosong.png" width="260"/>

### 2. Create — add a student (Tambah Siswa)

| Empty form | Filled form | Result on Home |
|---|---|---|
| <img src="screenshots/02_form_tambah_kosong.png" width="220"/> | <img src="screenshots/03_form_tambah_terisi.png" width="220"/> | <img src="screenshots/04_home_setelah_tambah.png" width="220"/> |

The **Submit** button stays disabled until all three fields (name, address, phone) are filled in. After Submit, the data is saved to Firestore and the app returns to Home.

### 3. Read — list of students
After a second student is added, both records are loaded from Firestore and shown as cards.

<img src="screenshots/05_home_dua_data.png" width="260"/>

### 4. Read — student detail (Detail Siswa)
Tapping a card opens the detail screen, with a **Hapus** (delete) button and an edit (✏️) button.

<img src="screenshots/06_detail_siswa.png" width="260"/>

### 5. Update — edit a student (Edit Siswa)

| Edit form (existing data loaded) | Data changed | Result on Home |
|---|---|---|
| <img src="screenshots/07_form_edit.png" width="220"/> | <img src="screenshots/08_form_edit_diubah.png" width="220"/> | <img src="screenshots/09_home_setelah_edit.png" width="220"/> |

Siti Aminah's address changed from *Jl. Malioboro No. 5 Yogyakarta* to *Jl. Kaliurang Km. 7 Sleman*, and her phone number from *085711223344* to *089988776655*.

### 6. Delete — remove a student (Hapus)

| Detail before delete | Confirmation dialog | Result on Home |
|---|---|---|
| <img src="screenshots/10_detail_sebelum_hapus.png" width="220"/> | <img src="screenshots/11_dialog_hapus.png" width="220"/> | <img src="screenshots/12_home_setelah_hapus.png" width="220"/> |

Tapping **Hapus** shows the confirmation dialog *"Perhatian ! Apakah yakin akan menghapus ini ?"*. After tapping **Ya**, Budi Santoso is deleted from Firestore and is no longer in the list.

## How to run

1. Open the project in Android Studio (Gradle plugin 9.4.1).
2. Make sure `app/google-services.json` belongs to your Firebase project and that **Cloud Firestore** is enabled there.
3. Sync Gradle, then run the `app` configuration on an emulator or device with internet access.
