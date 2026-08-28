package db

import java.sql.{Connection, DriverManager, Statement}

object DatabaseProvider {

  private val url = "jdbc:h2:./data/bookmarks;DB_CLOSE_DELAY=-1;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE"

  def initialize(): Connection = {
    Class.forName("org.h2.Driver")

    val conn = DriverManager.getConnection(url)

    val stmt = conn.createStatement()
    stmt.execute("SET REFERENTIAL_INTEGRITY TRUE")
    stmt.close()

    createTables(conn)
    conn
  }

  private def createTables(conn: Connection): Unit = {
    val stmt = conn.createStatement()

    stmt.execute(
      """CREATE TABLE IF NOT EXISTS bookmarks (
        |  id          SERIAL PRIMARY KEY,
        |  url         VARCHAR(2048) NOT NULL,
        |  title       VARCHAR(512)  NOT NULL,
        |  description VARCHAR(4096),
        |  created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        |)""".stripMargin)

    stmt.execute(
      """CREATE TABLE IF NOT EXISTS tags (
        |  id   SERIAL PRIMARY KEY,
        |  name VARCHAR(128) NOT NULL UNIQUE
        |)""".stripMargin)

    stmt.execute(
      """CREATE TABLE IF NOT EXISTS bookmark_tags (
        |  bookmark_id INT NOT NULL,
        |  tag_id      INT NOT NULL,
        |  PRIMARY KEY (bookmark_id, tag_id),
        |  FOREIGN KEY (bookmark_id) REFERENCES bookmarks(id) ON DELETE CASCADE,
        |  FOREIGN KEY (tag_id)      REFERENCES tags(id)      ON DELETE CASCADE
        |)""".stripMargin)

    stmt.close()
  }
}
