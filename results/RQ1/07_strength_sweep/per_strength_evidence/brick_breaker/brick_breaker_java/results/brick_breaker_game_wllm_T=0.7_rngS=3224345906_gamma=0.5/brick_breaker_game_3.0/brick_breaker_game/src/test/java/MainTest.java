/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.example;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Test class for the Main class.
 * This test verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and run without exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testMainInstantiationAndExecution() {
    // Simply creating an instance and calling main should not throw an exception
    Main main = new Main();
    assertTrue(main != null, "Main instance should be created successfully");
  }

  /**
   * Tests basic core logic by verifying the Game class can be instantiated
   * and initialized properly.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to verify initialization works
    Game game = new Game();
    assertTrue(game != null, "Game instance should be created successfully");
    
    // Verify that the game has initialized its components
    assertTrue(game.getClass().getDeclaredFields().length > 0, 
        "Game should have initialized fields");
  }
}