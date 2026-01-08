package com.pro.Junit_Basic.LifecycleTest;

import org.junit.jupiter.api.*;

public class LifecycleTest {

    // 1. @BeforeAll - Runs ONCE before ALL tests
    // Must be static
    // Use for: Database connection, loading config
    @BeforeAll
    static void setupAll(){
        System.out.println("@BeforeAll - Executed once before all tests");
        System.out.println("Setting up test environment...\n");
    }

    // 2. @BeforeEach - Runs BEFORE EACH test
    // Use for: Initializing fresh test data
    @BeforeEach
    void setupEach(){
        System.out.println(" @BeforeEach - Preparing for next test");
    }

    // 3. @Test - Marks a test method
    @Test
    void firstTest(){
        System.out.println("@Test - Running firstTest()");
    }

    @Test
    @DisplayName("Custom test name displayed in reports")
    void secondTest(){
        System.out.println("@Test - Running secondTest()");
    }

    // 4. @Disabled - Skip this test
    @Test
    @Disabled("Not yet implemented")
    void skippedTest(){
        System.out.println("This won't run");
    }

    // 5. @AfterEach - Runs AFTER EACH test
    // Use for: Cleanup, resetting state
    @AfterEach
    void cleanupEach(){
        System.out.println("@AfterEach - Cleaning up after test\n");
    }

    // 6. @AfterAll - Runs ONCE after ALL tests
    // Must be static
    // Use for: Closing connections, cleanup
    @AfterAll
    static void cleanupAll(){
        System.out.println("@AfterAll - Executed once after all tests");
        System.out.println("Test Environment ");
    }

}
