
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.http.*

fun main() {
    embeddedServer(Netty, port = 8080) {
        routing {

            get("/") {
                call.respondText(
                    """
                    <!DOCTYPE html>
                    <html>
                    <head>
                        <title>UniLeeds Timetable</title>
                    </head>
                    <body>
                        <h1>UniLeeds Timetable</h1>
                        <p>Welcome to your student timetable.</p>

                        <h2>Student Services</h2>
                        <ul>
                            <li><a href="/timetable">View Timetable</a></li>
                            <li><a href="/notifications">View Notifications</a></li>
                        </ul>
                    </body>
                    </html>
                    """.trimIndent(),
                    ContentType.Text.Html
                )
            }

            get("/timetable") {
                val timetable = listOf(
                    "Monday 09:00 - Programming",
                    "Tuesday 11:00 - Databases",
                    "Wednesday 14:00 - Mathematics"
                )

                call.respondText(timetable.joinToString("\n"))
            }

            get("/notifications") {
                val notifications = listOf(
                    "Programming lecture moved to 10:00",
                    "Databases lecture cancelled"
                )

                call.respondText(notifications.joinToString("\n"))
            }
        }
    }.start(wait = true)
}
