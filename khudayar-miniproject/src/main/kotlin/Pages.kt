package com.example

// Escape text before placing it inside HTML.
fun escapeHtml(text: String): String = text.replace("&", "&amp;")
    .replace("<", "&lt;").replace(">", "&gt;")
    .replace("\"", "&quot;").replace("'", "&#39;")

// These settings are shared by visitors to this small local prototype.
var theme = "light"
var fontSize = 100
var notificationsRead = false

fun page(title: String, body: String): String {
    val count = DemoData.lectures.count { it.change.isNotEmpty() }
    val badge = if (notificationsRead || count == 0) "" else " <span class=\"badge\">$count</span>"
    return """
        <!DOCTYPE html>
        <html lang="en" style="font-size: $fontSize%">
        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1">
            <title>$title | UniLeeds Hub</title>
            <link rel="stylesheet" href="/assets/style.css">
        </head>
        <body class="$theme">
            <a class="skip" href="#main">Skip to content</a>
            <header>
                <a href="/">UniLeeds Hub</a>
                <nav>
                    <a href="/settings">Settings</a>
                    <a href="/notifications"><span aria-hidden="true">🔔</span> Notifications$badge</a>
                </nav>
            </header>
            <main id="main">
                <p>COMP2850 · Group 70 Mini Project</p>
                <a href="/">Home</a>
                <h1>$title</h1>
                $body
            </main>
        </body>
        </html>
    """.trimIndent()
}

fun panel(title: String, description: String, link: String): String = """
    <a class="card" href="$link">
        <h2>$title</h2>
        <p>$description</p>
    </a>
"""
