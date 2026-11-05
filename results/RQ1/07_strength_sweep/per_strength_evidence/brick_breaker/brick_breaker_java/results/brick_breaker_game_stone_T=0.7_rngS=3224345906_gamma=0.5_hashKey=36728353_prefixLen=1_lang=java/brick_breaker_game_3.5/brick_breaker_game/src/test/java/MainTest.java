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
 * This class verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Test that the Main class can be instantiated and run without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitialization() {
    // Simply test that the Main class can be loaded and doesn't throw exceptions
    // when the main method is called (without actually executing the game loop)
    assertDoesNotThrow(() -> {
      // We don't actually call main() here since it would start the game
      // Instead, we verify that the Game class can be instantiated properly
      Game game = new Game();
      assertNotNull(game);
    });
  }

  /**
   * Test core game logic by verifying that the Game class initializes correctly
   * and has the expected number of bricks.
   */
  @Test
  public void testGameInitialization() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that the game has the correct number of bricks
    assertEquals(50, game.getBricks().length, 
        "Game should have 50 bricks (10 columns * 5 rows)");
    
    // Verify that the paddle and ball are initialized
    assertNotNull(game.getPaddle(), "Paddle should be initialized");
    assertNotNull(game.getBall(), "Ball should be initialized");
  }
}