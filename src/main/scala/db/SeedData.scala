package db

import java.sql.Connection

object SeedData {

  def seed(conn: Connection): Unit = {
    // Check if already seeded — idempotent
    val checkStmt = conn.prepareStatement("SELECT COUNT(*) FROM bookmarks")
    val rs = checkStmt.executeQuery()
    rs.next()
    val count = rs.getInt(1)
    rs.close()
    checkStmt.close()

    if (count > 0) return

    val insertBookmark = conn.prepareStatement(
      "INSERT INTO bookmarks (url, title, description, created_at) VALUES (?, ?, ?, ?)",
      java.sql.Statement.RETURN_GENERATED_KEYS
    )
    val insertTag = conn.prepareStatement(
      "INSERT INTO tags (name) VALUES (?)",
      java.sql.Statement.RETURN_GENERATED_KEYS
    )
    val linkTag = conn.prepareStatement(
      "INSERT INTO bookmark_tags (bookmark_id, tag_id) VALUES (?, ?)"
    )

    // Helper to get or create a tag
    def getOrCreateTag(name: String): Int = {
      val find = conn.prepareStatement("SELECT id FROM tags WHERE name = ?")
      find.setString(1, name)
      val rs = find.executeQuery()
      val id = if (rs.next()) {
        rs.getInt(1)
      } else {
        insertTag.setString(1, name)
        insertTag.executeUpdate()
        val keys = insertTag.getGeneratedKeys
        keys.next()
        val newId = keys.getInt(1)
        keys.close()
        newId
      }
      rs.close()
      find.close()
      id
    }

    // Helper to insert a bookmark and return its id
    def insertBookmarkRow(url: String, title: String, desc: String, tags: Seq[String]): Unit = {
      insertBookmark.setString(1, url)
      insertBookmark.setString(2, title)
      insertBookmark.setString(3, desc)
      insertBookmark.setTimestamp(4, new java.sql.Timestamp(System.currentTimeMillis() - (tags.length * 86400000L)))
      insertBookmark.executeUpdate()
      val keys = insertBookmark.getGeneratedKeys
      keys.next()
      val bookmarkId = keys.getInt(1)
      keys.close()

      for (tag <- tags) {
        val tagId = getOrCreateTag(tag.trim.toLowerCase)
        linkTag.setInt(1, bookmarkId)
        linkTag.setInt(2, tagId)
        linkTag.executeUpdate()
      }
    }

    // ── Seed bookmarks ──

    insertBookmarkRow(
      url   = "https://www.scala-lang.org",
      title = "The Scala Programming Language",
      desc  = "Official website for Scala — a strong statically typed functional programming language running on the JVM.",
      tags  = Seq("scala", "programming", "jvm")
    )

    insertBookmarkRow(
      url   = "https://akka.io",
      title = "Akka — Build Concurrent, Distributed Applications",
      desc  = "Akka actor model toolkit for building highly concurrent, distributed, and resilient message-driven applications.",
      tags  = Seq("scala", "akka", "distributed-systems")
    )

    insertBookmarkRow(
      url   = "https://doc.akka.io/docs/akka-http/current",
      title = "Akka HTTP Documentation",
      desc  = "The official reference for Akka HTTP — routing DSL, marshalling, directives, and testing utilities.",
      tags  = Seq("akka", "http", "documentation", "scala")
    )

    insertBookmarkRow(
      url   = "https://www.h2database.com",
      title = "H2 Database Engine",
      desc  = "Fast, open-source, embedded Java SQL database. Supports disk-based and in-memory tables, perfect for development.",
      tags  = Seq("database", "jvm", "sql")
    )

    insertBookmarkRow(
      url   = "https://typelevel.org/cats",
      title = "Cats — Functional Programming Abstractions for Scala",
      desc  = "Library providing abstractions for functional programming in Scala, including type classes for monads and more.",
      tags  = Seq("scala", "functional-programming", "typelevel")
    )

    insertBookmarkRow(
      url   = "https://circe.github.io/circe",
      title = "Circe — JSON Library for Scala",
      desc  = "Flexible, purely functional JSON library for Scala built on Cats. Automatic derivation and compile-time codecs.",
      tags  = Seq("scala", "json", "functional-programming")
    )

    insertBookmarkRow(
      url   = "https://http4s.org",
      title = "http4s — Typeful, Functional HTTP for Scala",
      desc  = "A minimal, idiomatic Scala interface for HTTP services using pure functional programming with Cats Effect.",
      tags  = Seq("scala", "http", "functional-programming")
    )

    insertBookmarkRow(
      url   = "https://www.playframework.com",
      title = "Play Framework — High-Velocity Web Framework",
      desc  = "Reactive web framework for Java and Scala that emphasises developer productivity and a stateless architecture.",
      tags  = Seq("scala", "web", "play-framework")
    )

    insertBookmarkRow(
      url   = "https://www.jetbrains.com/idea",
      title = "IntelliJ IDEA — The Leading JVM IDE",
      desc  = "Powerful IDE with first-class Scala support, smart completion, refactoring tools, and sbt integration.",
      tags  = Seq("tooling", "jvm", "ide")
    )

    insertBookmarkRow(
      url   = "https://zio.dev",
      title = "ZIO — Type-safe, Composable Asynchronous Programming",
      desc  = "A zero-dependency Scala library for asynchronous and concurrent programming with powerful error handling.",
      tags  = Seq("scala", "asynchronous", "functional-programming")
    )

    insertBookmarkRow(
      url   = "https://fs2.io",
      title = "FS2 — Functional Streams for Scala",
      desc  = "Composable, purely functional streaming library with support for resource safety, concurrency, and I/O.",
      tags  = Seq("scala", "streaming", "functional-programming")
    )

    insertBookmarkRow(
      url   = "https://scalameta.org",
      title = "Scalameta — Library to Read, Analyze, Transform Scala",
      desc  = "Uniform metaprogramming toolkit for Scala: parse source, traverse trees, emit code — all from a single API.",
      tags  = Seq("scala", "metaprogramming", "tooling")
    )

    insertBookmark.close()
    insertTag.close()
    linkTag.close()
  }
}
