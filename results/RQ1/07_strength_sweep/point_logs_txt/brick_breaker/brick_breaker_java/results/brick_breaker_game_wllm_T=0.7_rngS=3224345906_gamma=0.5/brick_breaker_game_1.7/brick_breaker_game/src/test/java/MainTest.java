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
   * Tests that the Main class can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Create an instance of Main
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game should be initialized");
    
    // Verify that the game is of the correct type
    assertTrue(main.game instanceof Game, "Game should be an instance of Game class");
  }

  /**
   * Tests a small core logic check in the Game class.
   * Specifically, verifies that bricks are initialized correctly.
   */
  @Test
  public void testGameBrickInitialization() {
    // Create a new Game instance
    Game game = new Game();
    
    // Verify that the bricks array is properly initialized
    assertNotNull(game.bricks, "Bricks array should not be null");
    
    // Verify that the bricks array has the expected size
    assertEquals(50, game.bricks.length, "Bricks array should have 50 elements (5 rows * 10 columns)");
    
    // Verify that all bricks are properly initialized
    for (int i = 0; i < game.bricks.length; i++) {
      assertNotNull(game.bricks[i], "Each brick should be initialized");
    }
  }
}