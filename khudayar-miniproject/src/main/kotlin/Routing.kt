package com.example

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.http.content.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        staticResources("/assets", "static")

        get("/") {
            val body = """
                <p>Find your next lecture and access student services.</p>
                <div class="home-grid">
                    ${panel("Timetable", "Check lectures and changes.", "/timetable")}
                    ${panel("Room finder", "Find rooms and quiet study spaces.", "/rooms")}
                    ${panel("Announcements", "See important updates.", "/announcements")}
                    ${panel("Staff contacts", "Find lecturers and tutors.", "/staff")}
                </div>
            """
            call.respondText(page("Your campus, simplified", body), ContentType.Text.Html)
        }

        get("/rooms") {
            val query = call.request.queryParameters["q"] ?: ""
            val rooms = DemoData.findRooms(query)
            var results = ""
            for (room in rooms) {
                results += """
                    <article class="card">
                        <h2>${room.code} · ${room.building}</h2>
                        <p>${room.directions}</p>
                        <a href="https://www.google.com/maps/search/?api=1&amp;query=${room.building}+University+of+Leeds">Find building in Google Maps</a>
                    </article>
                """
            }
            if (rooms.isEmpty()) results = "<p>No rooms found. Try another name or code.</p>"
            val body = """
                <form action="/rooms" method="get">
                    <label for="q">Room code or building name</label>
                    <input id="q" name="q" value="${escapeHtml(query)}">
                    <button>Search</button>
                </form>
                <p><a class="button" href="/study-spaces">Quiet study spaces</a></p>
                <h2>Campus map</h2>
                <iframe title="University of Leeds campus map" src="https://maps.google.com/maps?q=University%20of%20Leeds&amp;z=16&amp;output=embed"></iframe>
                <p><a href="https://www.google.com/maps/search/?api=1&amp;query=University+of+Leeds">Open Google Maps</a></p>
                <p>Room information and indoor directions are examples.</p>
                $results
            """
            call.respondText(page("Smart room finder", body), ContentType.Text.Html)
        }

        get("/study-spaces") {
            var body = "<p><a href='/rooms'>Back to room finder</a></p><p>Example study space information.</p>"
            for (space in DemoData.spaces) {
                if (space.quietness == "Quiet") {
                    body += """
                        <article class="card">
                            <h2>${space.name}</h2>
                            <p>${space.hours}</p>
                            <p>${space.quietness} · ${space.minutes} minutes to next lecture</p>
                        </article>
                    """
                }
            }
            call.respondText(page("Quiet study spaces", body), ContentType.Text.Html)
        }

        get("/timetable") {
            var body = "<p>Example timetable</p>"
            for (lecture in DemoData.lectures) {
                body += """
                    <article class="card">
                        <h2>${lecture.name}</h2>
                        <p>${lecture.time} · ${lecture.room}</p>
                        <p class="important">${lecture.change}</p>
                        <a href="/rooms">Find room</a>
                    </article>
                """
            }
            call.respondText(page("My timetable", body), ContentType.Text.Html)
        }

        get("/notifications") {
            notificationsRead = true
            var body = ""
            for (lecture in DemoData.lectures) {
                if (lecture.change.isNotEmpty()) {
                    body += "<article class='card'><h2>${lecture.name}</h2><p>${lecture.change}</p></article>"
                }
            }
            call.respondText(page("Lecture notifications", body), ContentType.Text.Html)
        }

        get("/announcements") {
            var body = ""
            for (priority in listOf("High", "Medium", "Low")) {
                val heading = if (priority == "High") "Important" else priority
                body += "<h2 class='${priority.lowercase()}'>$heading</h2>"
                for (announcement in DemoData.announcements) {
                    if (announcement.priority == priority) {
                        body += "<h3>${announcement.title}</h3><p>${announcement.details}</p>"
                    }
                }
                body += "<hr>"
            }
            call.respondText(page("Priority announcements", body), ContentType.Text.Html)
        }

        get("/staff") {
            var body = "<h2>Lecturers</h2>"
            for (staff in DemoData.staff) {
                if (staff.role.contains("lecturer")) {
                    body += "<article class='card'><h3>${staff.name}</h3><p>${staff.email} (example)</p></article>"
                }
            }
            body += "<hr><h2>Personal tutor</h2>"
            for (staff in DemoData.staff) {
                if (staff.name == "Personal tutor") {
                    body += "<article class='card'><h3>${staff.name}</h3><p>${staff.email} (example)</p></article>"
                }
            }
            body += """
                <hr><h2>Email templates</h2>
                <form action="/email" method="post">
                    <label for="staff">Staff name</label><input id="staff" name="staff" required>
                    <label for="student">Your name</label><input id="student" name="student" required>
                    <label for="topic">Topic</label>
                    <select id="topic" name="topic">
                        <option>Coursework question</option><option>Lecture absence</option>
                        <option>Meeting request</option><option>Academic support</option>
                    </select>
                    <label for="module">Module or subject</label><input id="module" name="module" required>
                    <label for="details">Your question or reason</label><textarea id="details" name="details" required></textarea>
                    <button>Generate email</button>
                </form>
                <hr><h2>Frequently asked questions</h2>
                <h3>Who should I contact about coursework?</h3><p>Your module lecturer or module support channel.</p>
                <h3>Who should I contact about academic difficulties?</h3><p>Your personal tutor.</p>
                <h3>What should I include in an email?</h3><p>Your name, module code and a clear question.</p>
            """
            call.respondText(page("Staff directory", body), ContentType.Text.Html)
        }

        post("/email") {
            val form = call.receiveParameters()
            val staff = escapeHtml(form["staff"] ?: "")
            val student = escapeHtml(form["student"] ?: "")
            val topic = escapeHtml(form["topic"] ?: "")
            val module = escapeHtml(form["module"] ?: "")
            val details = escapeHtml(form["details"] ?: "")
            val body = """
                <p>Copy this draft into your email application.</p>
                <label for="subject">Subject</label><input id="subject" value="$topic - $module">
                <label for="draft">Email draft</label>
                <textarea id="draft" rows="10">Dear $staff,

I am writing regarding $module.

$details

Kind regards,
$student</textarea>
                <p><a href="/staff">Back to staff directory</a></p>
            """
            call.respondText(page("Email draft", body), ContentType.Text.Html)
        }

        get("/settings") {
            val body = """
                <p>Current mode: $theme · Text size: $fontSize%</p>
                <form action="/settings" method="post">
                    <label for="theme">Display mode</label>
                    <select id="theme" name="theme">
                        <option value="light" ${if (theme == "light") "selected" else ""}>Light mode</option>
                        <option value="dark" ${if (theme == "dark") "selected" else ""}>Night mode</option>
                        <option value="contrast" ${if (theme == "contrast") "selected" else ""}>High contrast</option>
                    </select>
                    <label for="size">Text size (%)</label>
                    <input id="size" name="size" type="number" min="90" max="150" step="10" value="$fontSize" required>
                    <button>Apply settings</button>
                </form>
            """
            call.respondText(page("Accessibility settings", body), ContentType.Text.Html)
        }

        post("/settings") {
            val form = call.receiveParameters()
            val selected = form["theme"] ?: "light"
            if (selected in listOf("light", "dark", "contrast")) theme = selected
            val size = form["size"]?.toIntOrNull() ?: 100
            if (size in 90..150) fontSize = size
            call.respondRedirect("/settings")
        }
    }
}
