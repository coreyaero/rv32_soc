ThisBuild / scalaVersion     := "2.13.18"
ThisBuild / version          := "0.0.1"
ThisBuild / organization     := "com.github.coreyaero"

val chiselVersion = "7.17.0"

lazy val root = (project in file("."))
  .settings(
    name := "rv32-soc",
    Compile / scalaSource := baseDirectory.value / "src",
    libraryDependencies += "org.chipsalliance" %% "chisel" % chiselVersion,
    scalacOptions ++= Seq(
      "-language:reflectiveCalls",
      "-deprecation",
      "-feature",
      "-Xcheckinit",
      "-Ymacro-annotations",
    ),
    addCompilerPlugin("org.chipsalliance" % "chisel-plugin" % chiselVersion cross CrossVersion.full),
  )
