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

package com.example.brickbreaker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the Main class.
 * This test verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Test that the Main class can be instantiated and run without exceptions.
   * This checks basic runtime wiring.
   */
  @Test
  public void testMainInstantiationAndExecution() {
    // Simply creating an instance and calling main should not throw an exception
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Test the core game logic by verifying the initial state of the game.
   * This checks one small core logic check.
   */
  @Test
  public void testGameInitialState() {
    // Create a game instance directly
    Game game = new Game();
    
    // Verify that the game has initialized the paddle correctly
    assertNotNull(game, "Game should be initialized");
    
    // Access private fields through reflection for testing
    try {
      // Test that the game has the expected number of bricks
      java.lang.reflect.Field bricksField = Game.class.getDeclaredField("bricks");
      bricksField.setAccessible(true);
      Object bricks = bricksField.get(game);
      
      // Verify the bricks array is initialized with the correct size
      assertTrue(bricks instanceof Brick[], "Bricks field should be an array of Brick");
      Brick[] bricksArray = (Brick[]) bricks;
      assertEquals(50, bricksArray.length, "There should be 50 bricks (5 rows * 10 columns)");
      
      // Verify that the first brick is properly initialized
      assertNotNull(bricksArray[0], "First brick should not be null");
      assertEquals(5, bricksArray[0].getY(), "First brick should be positioned at y=5");
      
    } catch (Exception e) {
      fail("Failed to access private fields: " + e.getMessage());
    }
  }
}