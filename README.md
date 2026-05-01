# 7.1P Lost and Found App

## Overview

This project is an Android Studio application  using **Java**, **XML**, and **SQLite**. The app allows users to create and manage lost and found adverts through a  mobile interface with local data persistence.

Users can:

- Create a new lost or found advert
- View all saved lost and found items
- Search and filter items by category
- Upload an image for each advert
- Remove adverts once the item has been resolved

The application stores advert data locally on the device using SQLite, so the data remains even after the app is closed or the device is restarted.

---

## Features

- Create a new advert with:
  - Lost or Found post type
  - Item name
  - Phone number
  - Description
  - Date
  - Location
  - Category
  - Image upload
  - Timestamp
- View all saved lost and found adverts in a list
- Search adverts by item details
- Filter adverts by category
- View full details of a selected advert
- Remove an advert after the item has been found or returned
- Store advert data locally using SQLite
- Display an image preview
- Add a date/time timestamp to each post
- Input validation
---

## Advert Details Stored

Each lost or found advert includes the following fields:

- Post type
- Item name
- Phone number
- Description
- Date
- Location
- Category
- Image URI
- Timestamp

### Example Categories

- Electronics
- Pets
- Wallets
- Keys
- Bags
- Other

---

## Project Structure

- `MainActivity.java` — displays the home screen and navigates to the main app features
- `activity_main.xml` — defines the main home screen layout
- `CreateAdvertActivity.java` — handles creating a new lost or found advert
- `activity_create_advert.xml` — layout for the create advert screen
- `ItemListActivity.java` — displays all saved lost and found adverts
- `activity_item_list.xml` — layout for the advert list screen
- `ItemDetailActivity.java` — displays the full details of a selected advert and allows removal
- `activity_item_detail.xml` — layout for the item detail screen
- `LostFoundAdapter.java` — connects lost and found item data to the RecyclerView
- `item_lost_found.xml` — layout for a single advert item in the list
- `LostFoundItem.java` — model class representing one lost or found advert
- `DatabaseHelper.java` — creates and manages the SQLite database
- `ic_image_placeholder.xml` — placeholder image used before an advert image is uploaded
- `ic_launcher_foreground.xml` — foreground resource for the app launcher icon
- `strings.xml` — stores text values used in the interface
- `colors.xml` — stores colour values used by the app
- `themes.xml` — defines the app theme and styling

---

## How the App Works

The user opens the application and is presented with the **Home** screen. From here, the user can choose to create a new advert or view all lost and found items.

When creating a new advert, the user enters:

- whether the item is Lost or Found
- item name
- phone number
- descripton
- date
- location
- category
- image

The user can  open the **Item List** screen to view all saved lost and found adverts. The list can be searched and filtered by category to help users find relevant items more easily.

When an advert is selected from the list, the app opens the Item Detail screen. This screen displays the full information for the selected advert, including the uploaded image and timestamp. The user can remove the advert once the item has been found.

All advert data is stored locally on the device, allowing the app to keep data between sessions.

---

## Technologies Used

- Java
- XML
- SQLite
- SQLiteOpenHelper
- RecyclerView
- Intent-based navigation
- Image Picker
- Date Picker
- Material Design Components

---

## How to Run the Project

1. Open the project in Android Studio
2. Allow Gradle to sync completely
3. Build the project
4. Run the app on an emulator or Android device

---

## Author

Rohan Korlahalli
