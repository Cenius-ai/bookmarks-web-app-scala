package bookmarks

import java.sql.Connection

case class Bookmark(id: Int, url: String, title: String, description: Option[String], createdAt: String, tags: Seq[String])

object BookmarkRepository {

  def listAll(conn: Connection): Seq[Bookmark] = {
    val sql =
      """SELECT b.id, b.url, b.title, b.description, b.created_at,
        |       COALESCE(GROUP_CONCAT(t.name ORDER BY t.name), '') AS tag_names
        |FROM bookmarks b
        |LEFT JOIN bookmark_tags bt ON b.id = bt.bookmark_id
        |LEFT JOIN tags t ON bt.tag_id = t.id
        |GROUP BY b.id
        |ORDER BY b.created_at DESC""".stripMargin

    val stmt = conn.prepareStatement(sql)
    val rs = stmt.executeQuery()
    val bookmarks = Iterator.continually(rs).takeWhile(_.next()).map { _ =>
      val tags = if (rs.getString("tag_names").nonEmpty)
        rs.getString("tag_names").split(",").toSeq
      else Seq.empty
      Bookmark(
        id          = rs.getInt("id"),
        url         = rs.getString("url"),
        title       = rs.getString("title"),
        description = Option(rs.getString("description")),
        createdAt   = rs.getTimestamp("created_at").toString.substring(0, 19),
        tags        = tags
      )
    }.toVector
    rs.close()
    stmt.close()
    bookmarks
  }

  def listByTag(conn: Connection, tag: String): Seq[Bookmark] = {
    val sql =
      """SELECT b.id, b.url, b.title, b.description, b.created_at,
        |       COALESCE(GROUP_CONCAT(t2.name ORDER BY t2.name), '') AS tag_names
        |FROM bookmarks b
        |JOIN bookmark_tags bt ON b.id = bt.bookmark_id
        |JOIN tags t ON bt.tag_id = t.id
        |LEFT JOIN bookmark_tags bt2 ON b.id = bt2.bookmark_id
        |LEFT JOIN tags t2 ON bt2.tag_id = t2.id
        |WHERE LOWER(t.name) = LOWER(?)
        |GROUP BY b.id
        |ORDER BY b.created_at DESC""".stripMargin

    val stmt = conn.prepareStatement(sql)
    stmt.setString(1, tag.trim)
    val rs = stmt.executeQuery()
    val bookmarks = Iterator.continually(rs).takeWhile(_.next()).map { _ =>
      val tags = if (rs.getString("tag_names").nonEmpty)
        rs.getString("tag_names").split(",").toSeq
      else Seq.empty
      Bookmark(
        id          = rs.getInt("id"),
        url         = rs.getString("url"),
        title       = rs.getString("title"),
        description = Option(rs.getString("description")),
        createdAt   = rs.getTimestamp("created_at").toString.substring(0, 19),
        tags        = tags
      )
    }.toVector
    rs.close()
    stmt.close()
    bookmarks
  }

  def create(conn: Connection, url: String, title: String, description: Option[String], tagNames: Seq[String]): Int = {
    // Insert bookmark
    val insertBm = conn.prepareStatement(
      "INSERT INTO bookmarks (url, title, description) VALUES (?, ?, ?)",
      java.sql.Statement.RETURN_GENERATED_KEYS
    )
    insertBm.setString(1, url)
    insertBm.setString(2, title)
    insertBm.setString(3, description.orNull)
    insertBm.executeUpdate()
    val keys = insertBm.getGeneratedKeys
    keys.next()
    val bookmarkId = keys.getInt(1)
    keys.close()
    insertBm.close()

    // Find or create each tag and link
    val findTag = conn.prepareStatement("SELECT id FROM tags WHERE name = ?")
    val insertTag = conn.prepareStatement(
      "INSERT INTO tags (name) VALUES (?)",
      java.sql.Statement.RETURN_GENERATED_KEYS
    )
    val linkTag = conn.prepareStatement(
      "INSERT INTO bookmark_tags (bookmark_id, tag_id) VALUES (?, ?)"
    )

    for (tag <- tagNames.map(_.trim.toLowerCase).filter(_.nonEmpty)) {
      findTag.setString(1, tag)
      val rs = findTag.executeQuery()
      val tagId = if (rs.next()) {
        rs.getInt(1)
      } else {
        insertTag.setString(1, tag)
        insertTag.executeUpdate()
        val tk = insertTag.getGeneratedKeys
        tk.next()
        val newId = tk.getInt(1)
        tk.close()
        newId
      }
      rs.close()

      linkTag.setInt(1, bookmarkId)
      linkTag.setInt(2, tagId)
      linkTag.executeUpdate()
    }

    findTag.close()
    insertTag.close()
    linkTag.close()

    bookmarkId
  }

  def allTags(conn: Connection): Seq[(String, Int)] = {
    val sql =
      """SELECT t.name, COUNT(bt.bookmark_id) AS cnt
        |FROM tags t
        |JOIN bookmark_tags bt ON t.id = bt.tag_id
        |GROUP BY t.name
        |ORDER BY cnt DESC, t.name""".stripMargin

    val stmt = conn.prepareStatement(sql)
    val rs = stmt.executeQuery()
    val tags = Iterator.continually(rs).takeWhile(_.next()).map { _ =>
      (rs.getString("name"), rs.getInt("cnt"))
    }.toVector
    rs.close()
    stmt.close()
    tags
  }
}
