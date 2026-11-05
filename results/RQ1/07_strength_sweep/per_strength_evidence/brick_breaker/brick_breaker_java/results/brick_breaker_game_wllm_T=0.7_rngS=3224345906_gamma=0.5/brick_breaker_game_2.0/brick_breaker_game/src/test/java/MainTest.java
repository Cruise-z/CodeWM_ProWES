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
 * Test class for the Main class to verify basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Create Main instance - this should not throw any exceptions
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game should be initialized in Main");
    
    // Verify that the game is of the correct type
    assertTrue(main.game instanceof Game, "Game field should be an instance of Game");
  }

  /**
   * Tests a small core logic check: verifies that the Game initializes bricks correctly.
   * This checks one small core rule from the Game class.
   */
  @Test
  public void testGameInitializesBricksCorrectly() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that bricks array is initialized
    assertNotNull(game.bricks, "Bricks array should be initialized");
    
    // Verify that the number of bricks matches expected count (5 rows * 10 columns)
    assertEquals(50, game.bricks.length, "There should be 50 bricks (5 rows * 10 columns)");
    
    // Verify that all bricks are initialized (not null)
    for (int i = 0; i < game.bricks.length; i++) {
      assertNotNull(game.bricks[i], "All bricks should be initialized (index " + i + ")");
    }
  }
}