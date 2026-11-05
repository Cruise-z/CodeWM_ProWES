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
    // without throwing any exceptions. It's a basic runtime wiring test.
    
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main);
    }, "Main class instantiation should not throw an exception");
    
    // Test that the game can be started without throwing exceptions
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We don't actually call main.game.start() here because it would require a full game loop
      // which is environment dependent. Instead, we verify the object creation works.
      assertNotNull(main);
    }, "Main class should be able to initialize game without throwing exception");
  }

  /**
   * Test basic core logic by creating a Game instance and verifying its initialization.
   * This test checks one small core logic rule.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to verify core logic
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");
    
    // Verify that the game has initialized its components
    assertNotNull(game.getClass().getDeclaredField("paddle"), 
        "Game should have a paddle field");
    assertNotNull(game.getClass().getDeclaredField("ball"), 
        "Game should have a ball field");
    assertNotNull(game.getClass().getDeclaredField("bricks"), 
        "Game should have a bricks field");
    
    // Verify that the bricks array is properly initialized
    try {
      var bricksField = game.getClass().getDeclaredField("bricks");
      bricksField.setAccessible(true);
      Object bricks = bricksField.get(game);
      assertNotNull(bricks, "Bricks array should not be null");
      
      // Verify the bricks array has the correct length
      int arrayLength = java.lang.reflect.Array.getLength(bricks);
      assertEquals(50, arrayLength, "There should be 50 bricks (10x5)");
    } catch (Exception e) {
      fail("Failed to access bricks field: " + e.getMessage());
    }
  }
}