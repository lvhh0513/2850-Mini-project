package com.example

object DemoData {
    val rooms = listOf(
        Room("EC 1.01", "Engineering", "Use the main entrance and go to floor 1.", 100, 100),
        Room("Chemistry LT A", "Chemistry", "Enter the building and follow signs to lecture theatre A.", 310, 100),
        Room("Parkinson 2.03", "Parkinson", "Use the main entrance and go to floor 2.", 100, 230)
    )
    val lectures = listOf(
        Lecture("COMP2850", "Monday 11:00", "EC 1.01", "Room changed from Parkinson 2.03"),
        Lecture("COMP2860", "Monday 14:00", "Chemistry LT A", "Time changed from 13:00"),
        Lecture("COMP2870", "Tuesday 10:00", "Parkinson 2.03", "Cancelled")
    )
    val announcements = listOf(
        Announcement("Lecture cancelled", "High", "COMP2870 on Tuesday is cancelled."),
        Announcement("Library opening hours", "Medium", "Check the library website before travelling."),
        Announcement("Society event", "Low", "A student society event is planned for Friday.")
    )
    val spaces = listOf(
        StudySpace("Engineering study area", "Open 09:00–18:00 (demo)", "Moderate", 2),
        StudySpace("Library quiet zone", "Open 08:00–20:00 (demo)", "Quiet", 6)
    )
    val staff = listOf(
        Staff("COMP2850 lecturer", "COMP2850 lecturer", "lecturer2850@example.com"),
        Staff("COMP2860 lecturer", "COMP2860 lecturer", "lecturer2860@example.com"),
        Staff("COMP2870 lecturer", "COMP2870 lecturer", "lecturer2870@example.com"),
        Staff("Personal tutor", "Academic support", "tutor@example.com")
    )
    fun findRooms(query: String): List<Room> = rooms.filter {
        it.code.contains(query.trim(), ignoreCase = true) || it.building.contains(query.trim(), ignoreCase = true)
    }
}
