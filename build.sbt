lazy val root = project
.in(file("."))
.settings(
  name := "opaquetypehierarchy",
  version := "0.1.0-SNAPSHOT",
  scalaVersion := "3.3.7",
  scalacOptions ++= Seq(
    "-deprecation",
    "-encoding", "UTF-8",
    "-feature",
    "-language:strictEquality",
    "-indent",
    "-java-output-version:21",
    "-new-syntax",
    "-unchecked",
    "-uniqid",
    "-Werror",
    "-Wunused:all",
    "-Xverify-signatures",
    "-Yexplicit-nulls",
    "-Ysafe-init",
  ),
)
