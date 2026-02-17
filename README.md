# Purpose

Test the performance difference between Rust and C# native library loaded in JVM via JNI or FFM. The result of these performance tests will be used to determine the langugage for a native library that converts LittleTiles structure format into 3D models.

# Setup

Prerequisities:
 - **.NET Core 8.0** to run `dotnet`
 - **rustup** to run `cargo`
 - **Java 22+** to run Java with FFM API support*

* Use the gradle.properties file to set the path to your Java 22+ installation.

# Running the tests

 Run `gradlew run` inside the `java` folder

# TODO

 - add performance testing algorithms to both implementations, preferably with the use of hashmaps and other data structures that could be used by a 3D OBJ conversion library
 - add params that get replaced/injected using Gradle? (so I don't have to change everything in 3 different places)
