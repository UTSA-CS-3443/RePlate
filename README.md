# README

# RePlate: A pantry tracker that helps you use your food before it goes to waste

## Motivation

RePlate was made to help people take control of their groceries, cutting down on wasted food and money by keeping track of everything they have at home. One of our main target audiences is college students, who don't always have time to dig through their pantry to see what's about to expire. RePlate shows what's expiring soon and what's already gone bad, and lets users check what they have at home while they're out running errands.

## Build Status

RePlate is fully functional, with only minor polish remaining.

## Code Style

The app is written in Java using JavaFX, with FXML for the screen layouts.

## Features

- **Dashboard:** shows food expiring within the next week, soonest first
- **Pantry:** lists all your food with category icons, search, and category filters
- **Add Food:** add items with name, category, quantity, unit, expiration date and notes
- **Edit Food:** update or remove any item from the pantry
- **Expired:** review expired food, select items, and remove them in bulk
- **Saved data:** all changes are saved to a CSV file and stay after the app closes

## Preview of the App

[Figma Design](https://www.figma.com/design/fbqoDmkQDJQLPPD4zVvnh9/RE-Plate-Prototype?node-id=0-1&t=DKZpWHUYQbTO12Bl-1)

## A Video Demonstration of the App

[Project Demo](https://drive.google.com/file/d/1VSmlS6lsaBjLUSLSUZuSXk7Ax1YUm-Qp/view?usp=sharing)

## Tech Used

We used IntelliJ IDEA to write the app, JavaFX and Scene Builder to build the screens, JavaFX CSS for styling, and Maven to manage dependencies. All pantry data is stored in a CSV file.

## Known Issues

The recipe feature, which would suggest meals based on what's in the pantry, was planned but cut from this version. 

## How to Run

1. Open the project folder in IntelliJ IDEA
2. Run `RePlateLauncher` (`src/main/java/edu/utsa/cs3443/replate/RePlateLauncher.java`).

Run the app from the project root so it can find `data/RePlateFoodPantry.csv`.

## How to use

The app is simple to use. The Dashboard is the home screen and shows food that expires within the next week. The Pantry lists all your food, with search and category filters, and the pencil and trash icons let you edit or delete any item. Add Food is where you enter new items with a name, category, quantity, unit, expiration date and notes. The Expired page shows food that has already expired, where you can select items and remove them all at once. You can move between screens with the sidebar.

## Tech Stack

- **Language:** Java
- **UI:** JavaFX 21 with FXML layouts (built in Scene Builder)
- **Styling:** JavaFX CSS (`dashboard-javafx.css`)
- **Build:** Maven (wrapper included)
- **Data:** CSV file (`data/RePlateFoodPantry.csv`)

## Data Format

Each row in `data/RePlateFoodPantry.csv`:

```
item_id,food_name,category,amount,unit,purchased_on,best_before,notes
RP-VEG-0284,Baby spinach,Vegetable,1,bag,2026-09-27,2026-10-01,Wash before using
```

## Credits

Chris, Caitlyn and Rudy (CS 3443 Application Programming, UTSA).
