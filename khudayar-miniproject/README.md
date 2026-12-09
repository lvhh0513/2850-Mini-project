# UniLeeds Hub – COMP2850 Group 70

A Kotlin and Ktor web app using HTML and CSS.

## Run

Requires Java 21 and internet access for the first build.

Windows: ` .\gradlew.bat run `

Linux/macOS: `sh gradlew run`

Open http://localhost:8080. Stop with Ctrl+C.

The launcher downloads the official Gradle wrapper JAR if missing. Gradle then downloads the distribution and dependencies. Main.kt starts the server directly on port 8080; no application.conf or version catalog is required.

## Tests

Windows: ` .\gradlew.bat test `

## Features

- Timetable and lecture notifications
- Room finder, campus map and quiet study spaces
- Priority announcements
- Staff contacts, email templates and FAQs
- Night mode, high contrast and adjustable text size

## Files

- Main.kt: starts the server
- Routing.kt: handles requests
- Models.kt: data structures
- DemoData.kt: sample data and search
- Pages.kt: shared HTML
- style.css: appearance
- ServerTest.kt: automated tests

## Limitations

- University data is illustrative.
- Settings and notification state are shared and reset on restart.
- Google Maps needs internet access.
- Offline timetable is not included.
