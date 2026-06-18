# Flames - Biomass Trader App

A modern Android application built with Kotlin and Jetpack Compose for trading and managing biomass transactions.

## Features

- **User Authentication**: Login and registration for customers and admin users
- **Customer Dashboard**: View and place biomass orders, track order status
- **Admin Dashboard**: Manage orders, view customer list, approve/reject orders
- **Local Database**: Room database for persistent data storage
- **Modern UI**: Built with Jetpack Compose and Material3 design

## Project Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/example/
│   │   │   ├── data/
│   │   │   │   ├── model/          # Data models (Customer, Order)
│   │   │   │   ├── database/       # Room DAOs and Database
│   │   │   │   └── repository/     # Repository pattern
│   │   │   ├── ui/
│   │   │   │   ├── screens/        # Compose screens
│   │   │   │   ├── theme/          # Theme and styling
│   │   │   │   └── viewmodel/      # ViewModels
│   │   │   └── MainActivity.kt
│   │   └── res/
│   └── test/                        # Unit tests
```

## Building the APK

### Prerequisites
- Android SDK 24+
- Gradle
- Java 17+

### Steps

1. Clone the repository:
```bash
git clone https://github.com/hameeabdul02/Flames.git
cd Flames
```

2. Build the APK:
```bash
./gradlew build
```

3. Generate signed APK (for release):
```bash
./gradlew bundleRelease
```

The APK files will be generated in `app/build/outputs/apk/`

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose + Material3
- **Database**: Room ORM
- **Architecture**: MVVM + Repository Pattern
- **Async**: Coroutines + Flow

## Authentication

- **Customer Login**: Email/Password
- **Admin Login**: Use admin@example.com / admin

## License

This project is licensed under the MIT License.

## Author

hameeabdul02 - Flames Team
