# Brochure App

A Kotlin Android app that fetches, filters, and displays brochures from a remote API. Built with **Jetpack Compose**, **Coroutines**, **Flow**, **Hilt**, and **Retrofit**.

---

## Features

- Fetches brochures and premium brochures from a remote API
- Filters brochures by distance
- Handles network and parsing errors gracefully
- Displays brochures using Jetpack Compose
- Supports Live updates with `StateFlow`
- Unit tested using **JUnit**, and **Mockito**

---

## Architecture

- **MVVM** (Model-View-ViewModel)
- **Repository Pattern** for data fetching
- **NetworkResult** sealed class for handling **Loading**, **Success**, and **Error**
- **ErrorType** sealed class for detailed error handling
- **Hilt** for dependency injection
- **Retrofit + OkHttp** for network calls
- **Kotlinx Serialization** for JSON parsing

---

## Packages

- `data.model` – Data classes: `Brochure`, `Publisher`, `BroucherResponse`, etc.
- `data.remote` – Retrofit API interface
- `data.repository` – Repository implementation
- `data.network` – `NetworkResult` sealed class
- `data.error` – `ErrorType` and `ErrorMapper`
- `domain` – Use cases (`GetFilteredBrochures`)
- `ui` – Composable screens and components
- `viewmodel` – `BrochureViewModel`

---

## Dependencies

- Kotlin 1.8+
- Jetpack Compose
- Hilt for DI
- Retrofit + OkHttp
- Kotlinx Serialization
- Coroutine + Flow
- Mockito, JUnit (for testing)

---

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/amitne7/brochures_list_task.git
cd brochures_list_task
