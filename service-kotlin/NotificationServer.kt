import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.routing.*
import io.ktor.server.websocket.*
import io.ktor.websocket.*
import java.time.Duration

fun main() {
    embeddedServer(Netty, port = 8081) {
        install(WebSockets) { pingPeriod = Duration.ofSeconds(15) }
        routing {
            webSocket("/ws") {
                for (frame in incoming) {
                    if (frame is Frame.Text) {
                        outgoing.send(Frame.Text("Server received: ${frame.readText()}"))
                    }
                }
            }
        }
    }.start(wait = true)
}
