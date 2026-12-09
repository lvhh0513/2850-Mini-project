package com.example

data class Room(val code: String, val building: String, val directions: String, val x: Int, val y: Int)
data class Lecture(val name: String, val time: String, val room: String, val change: String = "")
data class Announcement(val title: String, val priority: String, val details: String)
data class StudySpace(val name: String, val hours: String, val quietness: String, val minutes: Int)
data class Staff(val name: String, val role: String, val email: String)
