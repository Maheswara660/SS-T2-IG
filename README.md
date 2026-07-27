# Galeria – Task 2: Image Gallery App

Galeria is a simple Android image gallery application used to view images. Developed as part of the **Saiket Systems Android Development Internship**, the application utilizes classic Android View components to display a grid-based stream of logical technology nodes, featuring a dark tech‑themed aesthetic, **sharp grid item corners**, and instant click Toast alerts.

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-0095D5?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Android_SDK-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android SDK" />
  <img src="https://img.shields.io/badge/GridView_Layout-4285F4?style=for-the-badge&logo=android&logoColor=white" alt="GridView" />
  <img src="https://img.shields.io/badge/Gradle_Build-02303A?style=for-the-badge&logo=gradle&logoColor=white" alt="Gradle" />
  <img src="https://img.shields.io/badge/Build-Passing-brightgreen?style=for-the-badge" alt="Build Status" />
</p>


---

## 📱 Visual Overview

Below is the user flow displaying the image gallery stream and click Toast alerts:

| 1. Grid Gallery Stream | 2. Image Selection Action |
| :---: | :---: |
| <img src="assets/app.png" width="300" alt="Gallery Grid Screen"/> | <img src="assets/app_toast.png" width="300" alt="Toast Action Alert"/> |

---

## 🎯 Objectives
- Build a structured grid layout using the classic Android `<GridView>` container.
- Implement data binding by subclassing `BaseAdapter` to populate items.
- Establish click interaction responses using `OnItemClickListener` on grid cells.
- Verify screen layout padding alignment and system-bar insets when edge-to-edge drawing is enabled.
- Design custom shape elements with **sharp corners** matching industrial/tech themes.

---

## 📂 Key Features

1. **System Grid stream**: Arranges items in a sleek, responsive two-column grid.
2. **Dynamic BaseAdapter Binding**: Connects layout nodes dynamically, loading resource drawables and labels.
3. **High-Tech Graphics**: Populates the gallery using six futuristic vector icons:
   *   **Microchip Core** (`ic_tech_chip.xml`)
   *   **Global Network** (`ic_tech_globe.xml`)
   *   **Sonar Scan** (`ic_tech_radar.xml`)
   *   **CPU Processor** (`ic_tech_processor.xml`)
   *   **Quantum Grid** (`ic_tech_quantum.xml`)
   *   **Security Shield** (`ic_tech_shield.xml`)
4. **Toast Notification Feedback**: Shows a floating system Toast message displaying the image's file name (e.g. `"Quantum Grid"`) immediately upon tapping a card.
5. **Dark Cyber Aesthetic**: Features flat, sharp-cornered border containers (`0dp` corners) with cyber-cyan strokes against a deep dark background (`#0A0F1D`).

---

## 🚀 Getting Started

1. **Clone the repository**:
   ```bash
   git clone https://github.com/Maheswara660/SS-T2-IG.git
   ```
2. **Open in Android Studio**:
   - Open Android Studio, navigate to **File > Open**, and select the cloned `Galeria` directory.
3. **Compile the App**:
   - Build a debug package:
     ```bash
     ./gradlew assembleDebug
     ```
   - Build a release package:
     ```bash
     ./gradlew assembleRelease
     ```
4. **Run**: Run the project on an active Android Virtual Device (AVD) or physical developer device.

---

## 🎓 Acknowledgments

- **Internship Program**: This project was developed as **Task 2: Image Gallery (Task ID: SS-T2-IG)** of the Android Development Internship Program at **Saiket Systems**.
- **Special Thanks**: Sincere thanks to the mentoring team at Saiket Systems for providing structured curriculum guidelines and learning resources.
- **Social Demographics**: Project demonstration video is published on LinkedIn using the official tags:
  - `#SaiKetSystemsJourney`
  - `#SaiKetExperience`
  - `#SaiKetInnovation`
  - `#SaiKetProjects`
- **Originality Note**: All source designs and code implementations represent original work in conformance with program guidelines.
