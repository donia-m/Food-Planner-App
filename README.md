# Food Planner Application

##  Project Description

Food Planner is an Android mobile application that helps users plan their weekly meals.

The application allows users to discover and search for meals, browse meal categories and countries, save their favorite meals, and plan meals for the current week.

The application is based on **TheMealDB API** for meal data.

##  Features

### 1. Meal of the Day

* Users can view a meal of the day for inspiration.

### 2. Search for Meals

Users can search for meals using:

* Country
* Ingredient
* Category

### 3. Categories

* Users can browse the available meal categories.
* Users can select a category to view its meals.

### 4. Countries

* Users can browse available countries.
* Users can view popular meals from each country.

### 5. Favorites

* Users can add meals to their favorites.
* Users can remove meals from their favorites.
* Favorite meals are stored locally using **Room Database**.
* Favorite meals can be accessed without an internet connection.

### 6. Weekly Meal Planning

* Users can view the meals planned for the current week.
* Users can add meals to their weekly meal plan.
* The weekly plan can be accessed when there is no network connection.

### 7. Authentication

The application supports:

* Sign Up
* Login
* Social Authentication
* Guest Mode

Registered users can synchronize and restore their data using Firebase.

### 8. Offline Mode

When there is no internet connection, users can still:

* View their favorite meals.
* View their current weekly meal plan.

### 9. Meal Details

When a user selects a meal, the application displays:

* Meal name
* Meal image
* Origin country
* Ingredients
* Cooking steps
* Embedded video
* Add/Remove from Favorites button

### 10. Splash Screen

* The application starts with an animated splash screen using **Lottie**.

##  Architecture

The application follows the **MVVM (Model–View–ViewModel)** architecture.

### Main Technologies

* **Kotlin**
* **Android Studio**
* **MVVM Architecture**
* **Material Design**
* **TheMealDB API**
* **Firebase Authentication**
* **Firebase**
* **Room Database**
* **SharedPreferences**
* **Lottie**

##  How to Run the Project

1. Clone the GitHub repository.
2. Open the project using Android Studio.
3. Wait for Gradle synchronization to complete.
4. Make sure the required Android SDK is installed.
5. Connect an Android device or start an Android Emulator.
6. Run the application from Android Studio.

##  How to Use the Application

The application flow follows the project demonstration:

1. Open the application.
2. View the animated splash screen.
3. Continue as a guest or log in/sign up.
4. Browse categories and countries.
5. Search for meals using the available search options.
6. Select a meal to view its details.
7. Add or remove the meal from Favorites.
8. Plan meals for the current week.
9. Access Favorites and the weekly plan when offline.
10. Registered users can synchronize and restore their data using Firebase.

##  Data Storage

The application uses different storage mechanisms for different purposes:

* **Room Database:** Local storage for favorite meals.
* **Firebase:** Authentication and synchronization/backup of user data.
* **SharedPreferences:** Keeps the user logged in after successful authentication.

##  Team Members

* Donia Mohamed Abdelaziz Mahmoud Mohamed 
* [Team Member 2]
* [Team Member 3]
* [Team Member 4]

##  Project Delivery

The project delivery includes:

* GitHub Repository
* APK
* Trello Link
* README File

##  Notes

The application implements the required project functionalities specified in the project requirements.

The **Calendar feature is not implemented because it is listed as a Bonus feature**.
