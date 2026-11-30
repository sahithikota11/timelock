# TIMELOCK

TIMELOCK is a Java app that lets people create digital time capsules for their future selves. Users can write personal messages, give their capsules a title, and choose a date when they want to open them.

## The Problem

We take pictures, write notes, and save memories all the time, but we don't always go back and look at them. TIMELOCK gives people a way to save their thoughts and experiences so they can revisit them later and see what their past selves were thinking.

## How It Works

Users can create a capsule by giving it a title, writing a message, and picking an unlock date. Once saved, the capsule stays locked until the date arrives.

All capsules are saved on the user's computer, so they don't disappear when the program is closed. Users can also view all their capsules, check which ones are locked or unlocked, search for a capsule by its title, and open messages once they're available.

## System Design

TIMELOCK is built using three main classes:

- **Main:** Displays the menu and handles what the user wants to do.
- **Capsule:** Stores the title, message, and unlock date for each capsule. It also checks whether the capsule is ready to be opened.
- **CapsuleManager:** Takes care of saving, loading, and searching through capsules.

## Features

- Create a capsule with a title and personal message.
- Pick a date for the capsule to unlock.
- Save capsules so they're still there the next time the app is opened.
- Keep capsules locked until their unlock date.
- View all saved capsules and their current status.
- Open and read capsules once they're unlocked.
- Search for capsules using their titles.

## Tech Stack

- **Java:** Used to build the application.
- **Java Time (`LocalDate`):** Used to keep track of unlock dates.
- **Java NIO (`Files` and `Path`):** Used to save and load capsule data.
- **Java Scanner:** Used to get input from the user.
- **Git and GitHub:** Used to track changes and manage the project.

TIMELOCK doesn't need any external libraries. It uses built-in Java features and requires Java 11 or later.

## Future Plans

I'd like to keep improving TIMELOCK by adding features like photo attachments and more customization options. This would let users make their capsules more personal and give them more ways to look back on their memories.
