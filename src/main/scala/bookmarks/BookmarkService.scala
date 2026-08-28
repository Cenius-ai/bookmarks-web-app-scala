package bookmarks

import java.sql.Connection

class BookmarkService(conn: Connection) {

  def listBookmarks(tagFilter: Option[String]): (Seq[Bookmark], Seq[(String, Int)], Option[String]) = synchronized {
    val bookmarks = tagFilter.filter(_.nonEmpty) match {
      case Some(tag) => BookmarkRepository.listByTag(conn, tag)
      case None      => BookmarkRepository.listAll(conn)
    }
    val tags = BookmarkRepository.allTags(conn)
    (bookmarks, tags, tagFilter.filter(_.nonEmpty))
  }

  def createBookmark(url: String, title: String, description: Option[String], tagsRaw: Option[String]): Int = synchronized {
    val tagNames = tagsRaw match {
      case Some(s) => s.split(",").map(_.trim).filter(_.nonEmpty).toSeq
      case None    => Seq.empty
    }
    BookmarkRepository.create(conn, url, title, description, tagNames)
  }
}
