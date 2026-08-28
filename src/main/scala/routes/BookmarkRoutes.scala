package routes

import akka.http.scaladsl.model.{ContentTypes, HttpEntity, StatusCodes}
import akka.http.scaladsl.model.headers.RawHeader
import akka.http.scaladsl.server.Directives._
import akka.http.scaladsl.server.Route
import bookmarks.BookmarkService

import scala.concurrent.ExecutionContext

class BookmarkRoutes(service: BookmarkService)(implicit ec: ExecutionContext) {

  private val securityHeaders = respondWithHeaders(
    RawHeader("X-Content-Type-Options", "nosniff"),
    RawHeader("X-Frame-Options", "DENY"),
    RawHeader("Referrer-Policy", "strict-origin-when-cross-origin"),
    RawHeader("Content-Security-Policy", "default-src 'self'; style-src 'self' 'unsafe-inline'; font-src 'self'; img-src 'self' data:")
  )

  val route: Route = securityHeaders {
    pathEndOrSingleSlash {
      get {
        parameter("tag".?) { tagParam =>
          val (bookmarks, allTags, currentTag) = service.listBookmarks(tagParam)
          val html = views.html.list(bookmarks, allTags, currentTag).toString
          complete(HttpEntity(ContentTypes.`text/html(UTF-8)`, html))
        }
      }
    } ~
    path("add") {
      get {
        val html = views.html.add().toString
        complete(HttpEntity(ContentTypes.`text/html(UTF-8)`, html))
      } ~
      post {
        formFields("url", "title", "description".?, "tags".?) { (url, title, description, tags) =>
          if (url.trim.isEmpty || title.trim.isEmpty) {
            val html = views.html.add(
              error = Some("URL and title are required."),
              formUrl = url,
              formTitle = title,
              formDesc = description.getOrElse(""),
              formTags = tags.getOrElse("")
            ).toString
            complete(StatusCodes.BadRequest, HttpEntity(ContentTypes.`text/html(UTF-8)`, html))
          } else {
            service.createBookmark(url.trim, title.trim, description.map(_.trim), tags)
            redirect("/", StatusCodes.SeeOther)
          }
        }
      }
    } ~
    pathPrefix("static" / Remaining) { file =>
      getFromResource(s"web/$file")
    } ~
    path("health") {
      get {
        complete(StatusCodes.OK, "ok")
      }
    }
  }
}
