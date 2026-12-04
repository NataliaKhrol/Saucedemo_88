package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class Boooo {
    @AfterEach
    public void tearDown() {
        System.out.println("v");
    }

    @Test
    public void checkLogin() {
        System.out.println("x");
    }

    @Test
    public void checkDownload() {
        System.out.println("c");
    }

    @BeforeEach
    public void setUp() {
        System.out.println("z");
    }
}
