# Compose Dynamic Dashboard

A metadata-driven dashboard built using **Jetpack Compose**, where UI widgets are rendered dynamically based on backend configuration rather than hardcoded layout positions.

This project focuses on **clean architecture, state isolation, and scalability**, not UI polish.

---

## 🧩 Overview

The dashboard renders a vertical list of widgets using metadata received from a simulated backend.  
Each widget is identified by a `type` and a unique `instanceId`, allowing multiple instances of the same widget type to coexist safely.

Supported widget types:
- **Banner Widget**
- **List Widget**

Widgets are rendered strictly in the order provided by metadata.

---

## 🏗 Architecture

The project follows an **MVVM-style architecture**:

- **UI (Composable functions)**  
  Responsible only for rendering state.

- **ViewModel**  
  Owns business logic and UI state.

- **Data layer**  
  Provides fake/static data generators to simulate backend APIs.

### Key architectural decisions:
- No business logic inside composables
- Dashboard owns the **only vertical scroll**
- Widgets are self-contained and reusable
- Easy to extend with new widget types

---

## 🧠 Widget Identity & State Management

Each widget instance is uniquely identified using an `instanceId`.

- `instanceId` is used as:
    - A stable key in `LazyColumn`
    - A parameter to scope each widget’s ViewModel
- This ensures:
    - Multiple widgets of the same type can appear safely
    - Widget state is fully isolated
    - No state leakage or recomposition bugs

---

## 🟦 Banner Widget

**Characteristics:**
- Stateless UI
- Fully data-driven
- Renders one or more banners horizontally

**Behavior:**
- Data is generated using the `instanceId`
- Supports multiple banner widgets on the same screen
- Uses `LazyRow` for horizontal rendering

---

## 📋 List Widget

**Characteristics:**
- Owns its own state
- Simulates async data loading
- Handles loading, success, and error states

**Behavior:**
- Each list widget fetches data independently
- State is scoped per `instanceId`
- No nested vertical scrolling (dashboard owns scroll)

---

## 🔄 Fake Data Layer

No real networking is used.

- Static data generators simulate backend responses
- Optional artificial delay mimics real API behavior
- Different `instanceId` values return different dummy data

---

## ⚖ Trade-offs & Future Improvements

If extended further, the following improvements could be added:

- Pagination support for list widgets
- Backend-driven widget configuration (styling, limits, actions)
- Retry mechanisms for error states
- Shared design system for consistent UI
- Analytics hooks per widget instance

---

## 🛠 Tech Stack

- Kotlin
- Jetpack Compose
- MVVM Architecture
- StateFlow & Coroutines
- Material 3

---

## ✅ Key Takeaway

This project demonstrates how to build a **scalable, metadata-driven UI system** in Jetpack Compose where widgets can be added, removed, or reordered entirely from backend configuration.
