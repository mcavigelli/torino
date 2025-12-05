name := """torino"""
organization := "org.examples"

version := "1.0-SNAPSHOT"

lazy val root = (project in file(".")).enablePlugins(PlayJava)


//scalaVersion := "2.13.18"
scalaVersion := "3.3.7"


libraryDependencies += guice
