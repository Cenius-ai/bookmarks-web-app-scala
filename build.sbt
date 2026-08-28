name := "bookmarks"
version := "1.0.0"
scalaVersion := "2.13.15"

enablePlugins(SbtTwirl)

// Twirl: the default source directory IS src/main/twirl already
// Add imports available in all templates
TwirlKeys.templateImports += "bookmarks._"

libraryDependencies ++= Seq(
  "com.typesafe.akka" %% "akka-http"            % "10.5.3",
  "com.typesafe.akka" %% "akka-actor-typed"     % "2.8.8",
  "com.typesafe.akka" %% "akka-stream"          % "2.8.8",
  "com.h2database"     % "h2"                   % "2.3.232",
  "org.slf4j"          % "slf4j-nop"            % "2.0.16"
)

// Quiet down Akka
run / fork := true
run / javaOptions += "-Dakka.loglevel=WARNING"
