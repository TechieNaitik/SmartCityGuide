# Smart City Guide

A fully functional **Android native mobile application** developed using **Java**, designed to help users explore a city's Points of Interest (POIs) such as tourist spots, restaurants, landmarks, and more. The application provides a fast, offline-first experience using **Room Database**, enhanced search features, customizable settings, and a powerful mapping interface using **OSMDroid**.

---

## 📱 Overview

The **Smart City Guide** app helps users navigate a city by combining:

* Local data storage for quick place retrieval
* User authentication and profile management
* Search and filter capabilities
* Proximity-based place discovery using GPS
* Map visualization using OSMDroid

This project demonstrates strong Android development fundamentals, including data persistence, responsive UI design, and location services.

---

## 🎯 Objectives

* Implement secure **user authentication** (Login & Registration)
* Store and manage data using **Room Persistence Library**
* Create a reusable **RecyclerView Adapter** for listing POIs
* Implement text-based search functionality
* Visualize nearby places using **OSMDroid maps** and **GPS proximity filtering**
* Provide user preferences such as **Dark Theme** and **Clear Favorites**
* Ensure smooth app startup using a **Splash Screen** and session persistence

---

## 🧩 System Architecture

The project follows a **client-side, data-centric architecture**:

### **View Layer (Activities/UI)**

Handles UI rendering, user input, and navigation.

### **Controller Layer (Adapters/Activities)**

Manages logic between UI components and the data layer.

### **Data Layer (Room Database)**

Consists of:

* Entities: `User`, `Place`
* DAOs: `UserDao`, `PlaceDao`
* Database: `AppDatabase`

### **System Services**

* **GPS** for retrieving location (FusedLocationProviderClient)
* **SharedPreferences** for session and theme tracking

---

## 📐 Application Flow

1. **SplashActivity** launches with an animation
2. Verifies login state via SharedPreferences
3. Redirects user to:

   * **DashboardActivity** (if logged in)
   * **LoginActivity** (if not logged in)
4. Users can navigate through:

   * Category Listings
   * Search
   * Favorites
   * Map View
   * Settings

---

## 🧱 Module Breakdown

### **1. Application Lifecycle**

* `SplashActivity`
* `AndroidManifest.xml`

Handles app launch, animation, and session-based redirection.

### **2. Authentication & Profile**

* `LoginActivity`
* `RegisterActivity`
* `ProfileActivity`
* `UserDao`

Provides secure login, registration, and profile updates.

### **3. Place Management**

* CRUD operations for POIs
* Add, edit, delete, favorite toggle functionality

### **4. Listing & Search**

* Displays categorized lists and search results
* Filters places based on user input

### **5. Location & Map Utilities**

* GPS-based proximity filtering
* OSMDroid map rendering and marker placement

---

## 🔧 Technologies & Dependencies

| Category | Technology                  | Purpose                       |
| -------- | --------------------------- | ----------------------------- |
| Language | Java                        | Core application logic        |
| Database | Room (androidx.room)        | Local persistent storage      |
| Location | FusedLocationProviderClient | GPS functionality             |
| Mapping  | OSMDroid                    | Open-source map visualization |
| Storage  | SharedPreferences           | Theme + session persistence   |

### **Key Gradle Dependencies**

```
implementation 'androidx.room:room-runtime:2.6.1'
annotationProcessor 'androidx.room:room-compiler:2.6.1'
implementation 'androidx.lifecycle:lifecycle-livedata:2.6.1'
implementation 'androidx.lifecycle:lifecycle-viewmodel:2.6.1'
implementation 'org.osmdroid:osmdroid-android:6.1.14'
```

---

## ⚙️ Core Logic Highlights

### **1. Interactive List Management**

* Uses RecyclerView with custom adapter
* Handles delete, favorite toggle, and detail view

### **2. Proximity-Based Map Visualization**

Uses OSMDroid + GPS to display nearby places with markers.

### **3. User Settings Management**

Includes:

* Dark Theme toggle
* Clear Favorites
* Language selection (placeholder)

---

## ✨ Feature Summary

### ✔ Session & Splash Screen

### ✔ Full authentication system

### ✔ CRUD operations for places

### ✔ Advanced search (name + description)

### ✔ GPS-based proximity filtering

### ✔ OSMDroid map with markers

### ✔ Settings (theme, favorites)

### ✔ Reusable architecture & adapter design

---

## 📊 Results & Observations

* Successfully integrates Room, GPS, and OSMDroid
* Efficient UI using RecyclerView
* Strong modularity via `PlacesAdapter`
* Stable mapping performance
* Room queries ensure fast data access

---

## 🏁 Conclusion

The **Smart City Guide** project is a complete Android application demonstrating:

* Strong command of Java
* Local data management using Room
* Location-based features
* Advanced UI and custom adapters
* Real-world map integration using OSMDroid

It is a polished, production-ready app suitable for academic, professional, and portfolio use.

---

## 🚀 Future Enhancements

* Migrate all DB calls to **ViewModel + Coroutines** (avoid main-thread queries)
* Add **turn-by-turn navigation** using osmdroid-routing
* Improve **accessibility** (contrast, screen-reader labels)
* Add **image upload support** for POIs

---

## 📄 License

This project is intended for educational and portfolio use.

---

## 👨‍💻 Developers

* **Naitik Shah** (12202130501081)
* **Nandish Shah** (12202130501083)
* **Brij Shah** (12302130503007)

---

## 🏫 Institution

**G H Patel College of Engineering & Technology**
CVM University, Bakrol, Anand
Department of Computer Engineering
