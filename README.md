# Kashta-Kala 🪵

**Digital Design Catalog for Carpenters**

An Android app built with Kotlin that helps local carpenters showcase modern furniture designs, estimate material costs, generate price quotes, and maintain a portfolio of their finished work.

---

## 📱 Features

### 1. **Design Catalog**
- Browse 15+ pre-loaded furniture designs (Sofas, Beds, Cabinets, Tables, Chairs)
- Filter by category
- Search by name
- Mark designs as favorites
- View detailed specifications and dimensions

### 2. **Material Estimator**
- Input custom dimensions (Width × Height × Depth in feet)
- Select wood type (Teak, Rosewood, Plywood, MDF, Sheesham, Pine)
- Automatic surface area calculation with 15% waste factor
- Real-time cost estimation based on wood type and labor
- Detailed breakdown display

### 3. **Price Quote Manager**
- Save estimates as customer quotes
- Store customer name, design details, and costs
- View all saved quotes with timestamps
- Delete quotes with confirmation
- Persistent storage using Room Database

### 4. **My Portfolio**
- Add photos of finished carpentry work
- Include title and description
- Gallery view of all portfolio items
- Delete items with confirmation
- Image picker integration

---

## 🛠️ Tech Stack

- **Language:** Kotlin
- **Architecture:** MVVM (Model-View-ViewModel)
- **UI:** Material Design 3, ViewBinding
- **Database:** Room (SQLite)
- **Navigation:** Navigation Component with Bottom Navigation
- **Image Loading:** Glide
- **Async:** Kotlin Coroutines + LiveData
- **Min SDK:** 24 (Android 7.0)
- **Target SDK:** 34 (Android 14)

---

## 📂 Project Structure

```
com.kashtakala/
├── data/
│   ├── model/          # Data classes (DesignItem, PriceQuote, PortfolioItem)
│   ├── dao/            # Room DAOs
│   ├── db/             # AppDatabase
│   ├── repository/     # Repository pattern
│   └── CatalogData.kt  # Pre-loaded design catalog
├── ui/
│   ├── splash/         # Splash screen
│   ├── main/           # MainActivity with bottom nav
│   ├── catalog/        # Design catalog + detail
│   ├── estimator/      # Material estimator
│   ├── quote/          # Saved quotes list
│   └── portfolio/      # Portfolio gallery
└── utils/              # Extensions, MaterialEstimator
```

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- JDK 8 or higher
- Android SDK 34

### Installation

1. **Clone or download** this project to your machine
2. **Open in Android Studio**
3. **Sync Gradle** (File → Sync Project with Gradle Files)
4. **Run** on an emulator or physical device (API 24+)

---

## 📐 Material Estimation Formula

The app calculates wood surface area using a **box-surface formula**:

```
Surface Area = 2×(W×H) + 2×(D×H) + 2×(W×D)
With 15% waste factor = Surface Area × 1.15
```

**Total Cost** = (Surface Area × Cost per Sq Ft) + Labor Cost

---

## 💾 Database Schema

### PriceQuote
- `id` (PK, auto-increment)
- `designName`, `customerName`
- `widthFt`, `heightFt`, `depthFt`
- `woodType`, `woodCostPerSqFt`, `laborCost`
- `totalSqFt`, `totalCost`
- `createdAt` (timestamp)

### PortfolioItem
- `id` (PK, auto-increment)
- `title`, `description`
- `imagePath` (URI string)
- `createdAt` (timestamp)

---

## 🎨 Design Highlights

- **Warm brown color scheme** reflecting wood/carpentry theme
- **Material Design 3** components (Cards, FAB, Bottom Nav)
- **Grid layout** for catalog and portfolio
- **Responsive UI** with NestedScrollView for long forms
- **Image placeholders** with vector drawables for all 15 designs

---

## 📸 Screenshots

*(Add screenshots here after running the app)*

---

## 🔮 Future Enhancements

- [ ] Cloud sync for quotes and portfolio
- [ ] PDF export for quotes
- [ ] WhatsApp share integration
- [ ] Multi-language support (Hindi, regional languages)
- [ ] AR preview of furniture designs
- [ ] Customer management module
- [ ] Invoice generation

---

## 👨‍💻 Developer

**MindMatrix VTU Internship Program**  
**Project #62:** Android App Development using GenAI - Kashta-Kala (Self-Employment)

---

## 📄 License

This project is for educational purposes as part of the MindMatrix VTU Internship Program.

---

## 🙏 Acknowledgments

- Material Design Icons
- Android Jetpack Libraries
- Room Database Documentation
- Kotlin Coroutines Guide

---

**Built with ❤️ for local artisans**
