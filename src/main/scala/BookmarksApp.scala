import akka.actor.typed.ActorSystem
import akka.actor.typed.scaladsl.Behaviors
import akka.http.scaladsl.Http

import db.DatabaseProvider
import db.SeedData
import bookmarks.BookmarkService
import routes.BookmarkRoutes

import scala.concurrent.{Await, ExecutionContextExecutor}
import scala.concurrent.duration._

object BookmarksApp {

  def main(args: Array[String]): Unit = {
    implicit val system: ActorSystem[Nothing] = ActorSystem(Behaviors.empty, "bookmarks")
    implicit val ec: ExecutionContextExecutor = system.executionContext

    val port = sys.env.get("PORT").flatMap(_.toIntOption).getOrElse(8080)

    // Initialize database and seed
    println("[bookmarks] Initializing database...")
    val conn = DatabaseProvider.initialize()
    println("[bookmarks] Database ready. Seeding if needed...")
    SeedData.seed(conn)
    println("[bookmarks] Seed complete.")

    val service = new BookmarkService(conn)
    val routes = new BookmarkRoutes(service)

    val bindingFuture = Http().newServerAt("0.0.0.0", port).bind(routes.route)

    bindingFuture.foreach { binding =>
      println(s"[bookmarks] Server online at http://0.0.0.0:${binding.localAddress.getPort}/")
    }

    // Keep the app running until the actor system terminates
    sys.addShutdownHook {
      bindingFuture.flatMap(_.unbind()).onComplete { _ =>
        conn.close()
        system.terminate()
      }
    }

    Await.result(system.whenTerminated, Duration.Inf)
  }
}
