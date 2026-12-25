package org.example;

public class App {

    public String getGreeting() {
        return "Welcome to CodeAlpha Java Gradle Project!";
    }

    public static void main(String[] args) {

        App app = new App();

        System.out.println("================================");
        System.out.println("   CODEALPHA JAVA APPLICATION");
        System.out.println("================================");
        System.out.println(app.getGreeting());
        System.out.println("Build Tool: Gradle");
        System.out.println("Programming Language: Java");
        System.out.println("================================");
    }
}
