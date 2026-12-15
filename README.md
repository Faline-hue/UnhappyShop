# HappyShop

A JavaFX project developed in IntelliJ using Maven (JDK 25, JavaFX 25), designed for CI553 coursework.

## ➡️ Setup

After opening the project in IntelliJ:
- Go to the `systemSetup` package.
- Run `SetOrderFileSystem` and `SetDatabase` **once only** to set up initial files and database.


## 🚀 Running the System

- Run `Launcher` each time you want to start the system.
- Extra Notes:
  If the database throws exceptions following a **branch switch** or when running on a **new machine**,
  run `SetDatabase` again to recreate a clean database.


## ⚠️ JavaFX Warning:  
If IntelliJ shows a harmless JavaFX native‑access warning during development,
see the comment in Launcher.java for details.

## 📌 Summary
- JavaFX project
- Developed in IntelliJ with Maven
- Easy setup and run



---
# Notes
## Project File Structure
- `Images/` - Contains all images used by the system during operation
- `Images_resetDB/` - Contains image files used when **initializing or resetting the database** to default state
- `orders/`
  - Stores all order files. Orders are organizes into **three subfolders** based on their current state:
    - Ordered
    - Picking
    - Collected
  - `orderCounter.txt` - Stores the **last used order ID**, which the system reads to generate the next order ID

## Order Storage Structure
- Orders are **stored as a file,** and they move between folders as its status changes
- **File naming** - Each order file is named using its **order ID** *Primary key*
- **Order Counter**
  - The file `orderCounter.txt` stores the last used order ID
  - When a new order is made it takes the number and increments it

---
# Task 1
- Organised Trolley
  - [x] Merge duplicate items
  - [x] Sort items by product ID
# Task 2
- Handling Stock Shortages
