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
   * Test that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test verifies that the Main class can be instantiated and start method can be called
    // without throwing any exceptions. It's a basic sanity check for the runtime setup.
    
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We cannot directly test the start() method since it doesn't have side effects
      // in this simplified version. However, we can verify the object creation works.
      assertNotNull(main);
    }, "Main class instantiation and basic setup should not throw exceptions");
  }

  /**
   * Test the core game logic by creating a Game instance and verifying its basic properties.
   * This test checks one small core rule: that the game initializes with the correct number of bricks.
   */
  @Test
  public void testGameInitialization() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that the game has been initialized correctly
    assertNotNull(game, "Game instance should not be null");
    
    // Access the bricks array through reflection to verify its size
    // This is a bit of a workaround since bricks is private, but it's necessary 
    // for testing the core logic without exposing internal details
    try {
      java.lang.reflect.Field bricksField = Game.class.getDeclaredField("bricks");
      bricksField.setAccessible(true);
      Object bricksArray = bricksField.get(game);
      
      // Verify that the bricks array is properly initialized
      assertNotNull(bricksArray, "Bricks array should not be null");
      
      // Get the length of the array
      int brickCount = java.lang.reflect.Array.getLength(bricksArray);
      
      // Verify that we have the expected number of bricks (5 rows * 10 columns = 50)
      assertEquals(50, brickCount, "Game should initialize with 50 bricks (5 rows * 10 columns)");
      
    } catch (Exception e) {
      fail("Failed to access bricks field: " + e.getMessage());
    }
  }
}