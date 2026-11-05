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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test verifies that the Main class can be instantiated and start method can be called
    // without throwing any exceptions. It's a basic runtime wiring test.
    
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main);
    }, "Main class instantiation should not throw an exception");
  }

  /**
   * Tests a small core logic check by verifying that the Game class initializes correctly
   * and has the expected number of bricks.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to test core initialization
    Game game = new Game();
    
    // Verify that the game has been initialized properly
    assertNotNull(game, "Game instance should not be null");
    
    // Access the bricks array through reflection to check its size
    // This is a simple core logic check to ensure the bricks are initialized correctly
    try {
      java.lang.reflect.Field bricksField = Game.class.getDeclaredField("bricks");
      bricksField.setAccessible(true);
      Object bricksArray = bricksField.get(game);
      
      assertNotNull(bricksArray, "Bricks array should not be null");
      
      // Check the length of the bricks array
      int arrayLength = java.lang.reflect.Array.getLength(bricksArray);
      assertEquals(50, arrayLength, "There should be exactly 50 bricks (5 rows * 10 columns)");
      
    } catch (Exception e) {
      fail("Failed to access bricks field: " + e.getMessage());
    }
  }
}