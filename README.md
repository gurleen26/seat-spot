# SeatSpot – Library Seat & Computer Reservation App

SeatSpot is an Android application designed to simplify the process of finding and reserving study spaces in a library. It allows students to explore library sections, check seat and computer availability, and manage their reservations through a mobile interface.

## Problem Statement

Students often struggle to find available library seats and computers, leading to wasted time and overcrowding. SeatSpot provides a mobile-based solution to check availability and reserve study spaces efficiently.

## Project Description

SeatSpot is developed using **Kotlin and Jetpack Compose** with Firebase integration. The application provides a convenient platform for students to explore library spaces, view seat and computer availability, make reservations, and access useful study resources.

## Features

- **User Authentication** – Register and log in securely using Firebase Authentication.
- **Library Navigation** – Explore library floors, areas, and sections.
- **Seat Availability** – View available seats and select a suitable study space.
- **Computer Availability** – Check computer availability in library labs.
- **Reservation Management** – Reserve study spaces and manage bookings.
- **Study Resources** – Access educational resources and learning platforms.
- **User-Friendly Interface** – Modern Android interface built with Jetpack Compose.

## Technology Stack

| Technology | Purpose |
|---|---|
| Kotlin | Android application development |
| Jetpack Compose | UI development |
| Firebase Authentication | User authentication |
| Cloud Firestore | Cloud database |
| Android Studio | Development environment |

## Application Workflow

1. The user registers or logs in to the application.
2. The user explores the available library floors and sections.
3. The user checks seat or computer availability.
4. The user selects a study space and makes a reservation.
5. The user can view and manage their reservations.

## Project Setup

### Prerequisites

- Android Studio
- Android SDK
- Kotlin support
- A Firebase project

### Installation

1. Clone the repository:

   ```bash
   git clone YOUR_REPOSITORY_URL
   ```

2. Open the project in Android Studio.

3. Connect the application to your Firebase project.

4. Ensure Firebase Authentication and Cloud Firestore are configured.

5. Sync the Gradle files.

6. Run the application on an Android emulator or physical device.

## Firebase Configuration

SeatSpot uses Firebase services for authentication and data storage.

To configure Firebase:

1. Create a project in the Firebase Console.
2. Register your Android application using its package name.
3. Download the `google-services.json` file.
4. Place the file inside the app module directory.
5. Enable the required Firebase Authentication provider.
6. Set up Cloud Firestore and configure appropriate security rules.

**Note:** Do not upload private keys, service account credentials, or other sensitive configuration files to a public repository.

## Future Enhancements

- QR code-based seat check-in
- Reservation cancellation and expiry notifications
- Improved reservation history
- Admin dashboard for library management
- Enhanced analytics for library space utilization

## Project Purpose

SeatSpot aims to make library space management more convenient by helping students find and reserve study spaces through a single mobile application.

---

**Developed as an Android application project using Kotlin, Jetpack Compose, and Firebase.**
