package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UltraSimpleTest {

    @Test
    void testUltraSimple() {
        System.out.println("=== ULTRA SIMPLE TEST ===");
        System.out.println("Si esto funciona, JUnit está bien");
        assertTrue(true);
    }

    @Test
    void testCucumberAvailable() {
        System.out.println("=== CHECKING CUCUMBER ===");
        try {
            Class<?> cucumberClass = Class.forName("io.cucumber.java.en.Given");
            System.out.println("✅ Cucumber classes found: " + cucumberClass);
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Cucumber classes NOT FOUND");
        }
    }
}
