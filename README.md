# CodeAlpha Task 3 – Java Application Using Gradle

## Project Overview

This project demonstrates Java application development and build automation using **Gradle**. It includes dependency management, automated unit testing with JUnit 5, application execution, and JAR packaging.

## Technologies Used

- Java 21
- Gradle 9.9.4
- Groovy DSL
- JUnit Jupiter
- Guava
- Git and GitHub
- Ubuntu (WSL)

## Project Structure

```text
CodeAlpha_Java_Gradle/
├── app/
│   ├── build.gradle
│   └── src/
│       ├── main/java/org/example/App.java
│       └── test/java/org/example/AppTest.java
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── gradlew
├── gradlew.bat
├── gradle.properties
├── settings.gradle
└── README.md
```

## Application Features

- Displays a customized welcome message.
- Uses Java 21.
- Uses Gradle for build automation.
- Manages dependencies through Gradle.
- Includes JUnit automated testing.
- Generates an executable application distribution and JAR archive.

## Installation and Setup

### 1. Install Java 21

```bash
sudo apt update
sudo apt install openjdk-21-jdk -y
```

Verify:

```bash
java -version
javac -version
```

### 2. Install Gradle using SDKMAN

```bash
sudo apt install curl unzip zip -y
curl -s "https://get.sdkman.io" | bash
source "$HOME/.sdkman/bin/sdkman-init.sh"
sdk install gradle
```

Verify:

```bash
gradle -version
```

### 3. Clone the Repository

```bash
git clone https://github.com/garbhanirakeshkumar/CodeAlpha_Java_Gradle.git
cd CodeAlpha_Java_Gradle
```

## Run the Application

```bash
./gradlew run
```

### Expected Output

```text
================================
   CODEALPHA JAVA APPLICATION
================================
Welcome to CodeAlpha Java Gradle Project!
Build Tool: Gradle
Programming Language: Java
================================
```

## Run Automated Tests

```bash
./gradlew test
```

The project uses JUnit Jupiter to verify the application's greeting message.

## Build the Project

```bash
./gradlew build
```

## Generate JAR File

```bash
./gradlew jar
```

Generated JAR location:

```text
app/build/libs/app.jar
```

Inspect the JAR:

```bash
jar tf app/build/libs/app.jar
```

## Useful Gradle Commands

| Command | Description |
|---|---|
| `./gradlew run` | Runs the application |
| `./gradlew test` | Runs unit tests |
| `./gradlew build` | Builds and tests the project |
| `./gradlew clean` | Removes generated build files |
| `./gradlew jar` | Generates JAR archive |
| `./gradlew tasks` | Lists available Gradle tasks |

## .gitignore

```gitignore
.gradle/
build/
app/build/
*.class
*.log
.idea/
.vscode/
```

## Project Outcome

Successfully developed and executed a Java application using Gradle, configured dependencies, implemented JUnit automated testing, and generated the application JAR and distribution archives.

## Author

**CodeAlpha Internship – Task 3**

GitHub Repository:

https://github.com/garbhanirakeshkumar/CodeAlpha_Java_Gradle

---

*This project was completed as part of the CodeAlpha DevOps Internship tasks.*
