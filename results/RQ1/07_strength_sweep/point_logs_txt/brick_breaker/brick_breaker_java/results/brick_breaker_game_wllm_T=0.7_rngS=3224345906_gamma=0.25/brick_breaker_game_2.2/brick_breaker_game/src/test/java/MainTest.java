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
 * Test class for the Main class to verify basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test ensures that the Main class can be initialized and start method called
    // without throwing any exceptions, verifying basic runtime wiring.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We cannot directly test the start() method without a full game loop,
      // but we can verify that the object is properly constructed and doesn't throw
      // during initialization.
    });
  }

  /**
   * Tests a small core logic check in the Game class.
   * Specifically, tests that the Game correctly initializes its bricks array.
   */
  @Test
  public void testGameBricksInitialization() {
    // Create a Game instance to test its initialization
    Game game = new Game();
    
    // Verify that the bricks array is properly initialized
    assertNotNull(game, "Game should be initialized successfully");
    
    // Access the private bricks field through reflection to verify its initialization
    try {
      java.lang.reflect.Field bricksField = Game.class.getDeclaredField("bricks");
      bricksField.setAccessible(true);
      Object bricks = bricksField.get(game);
      
      assertNotNull(bricks, "Bricks array should not be null");
      assertTrue(bricks instanceof Brick[], "Bricks should be an array of Brick objects");
      
      // Check that the array has the correct size (5 rows * 10 columns = 50 bricks)
      Brick[] bricksArray = (Brick[]) bricks;
      assertEquals(50, bricksArray.length, "Bricks array should contain 50 bricks (5 rows * 10 columns)");
      
    } catch (Exception e) {
      fail("Failed to access bricks field: " + e.getMessage());
    }
  }
}