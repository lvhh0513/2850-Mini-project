package com.example

import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.server.testing.*
import kotlin.test.*

class ServerTest {
    @Test fun roomSearch() {
        assertEquals(1, DemoData.findRooms("engineering").size)
        assertTrue(DemoData.findRooms("unknown").isEmpty())
    }
    @Test fun homePage() = testApplication {
        application { configureRouting() }
        val response = client.get("/")
        assertEquals(HttpStatusCode.OK, response.status)
        assertContains(response.bodyAsText(), "UniLeeds")
    }
    @Test fun missingRoom() = testApplication {
        application { configureRouting() }
        assertContains(client.get("/rooms?q=unknown").bodyAsText(), "No rooms found")
    }
    @Test fun quietStudySpaces() = testApplication {
        application { configureRouting() }
        assertContains(client.get("/rooms").bodyAsText(), "Quiet study spaces")
        val spaces = client.get("/study-spaces").bodyAsText()
        assertContains(spaces, "Library quiet zone")
        assertFalse(spaces.contains("Engineering study area"))
        assertFalse(client.get("/").bodyAsText().contains("href=\"/study-spaces\""))
    }
    @Test fun lectureUpdates() = testApplication {
        application { configureRouting() }
        assertContains(client.get("/notifications").bodyAsText(), "Cancelled")
        assertContains(client.get("/timetable").bodyAsText(), "Room changed")
    }
    @Test fun singleCampusMap() = testApplication {
        application { configureRouting() }
        val html = client.get("/rooms").bodyAsText()
        assertEquals(1, Regex("<iframe").findAll(html).count())
    }
    @Test fun expandedAnnouncements() = testApplication {
        application { configureRouting() }
        val html = client.get("/announcements").bodyAsText()
        assertContains(html, "Important</h2>")
        assertContains(html, "COMP2870 on Tuesday is cancelled.")
        assertFalse(html.contains("<details"))
    }
    @Test fun staffSections() = testApplication {
        application { configureRouting() }
        val html = client.get("/staff").bodyAsText()
        assertContains(html, "Lecturers</h2>")
        assertContains(html, "Personal tutor</h2>")
        assertContains(html, "Email templates</h2>")
        assertContains(html, "Frequently asked questions</h2>")
    }
}
