package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void appHasCorrectGreeting() {
        App app = new App();

        String expected = "Welcome to CodeAlpha Java Gradle Project!";

        assertEquals(expected, app.getGreeting());
    }
}
