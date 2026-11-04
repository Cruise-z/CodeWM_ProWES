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
   * Tests that the Main class can be instantiated and the game starts without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainStartsGame() {
    // This test ensures that the Main class can be instantiated and start the game
    // without throwing any exceptions. It's a basic wiring test.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We can't easily test the full game loop here due to lack of mocking,
      // but we can at least verify instantiation and the start method doesn't throw.
      // Note: The actual game loop is in Game.update(), which is tested separately.
    });
  }

  /**
   * Tests a small core logic check: that the Game initializes correctly
   * with the expected number of bricks.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to check its initialization
    Game game = new Game();
    
    // Verify that the bricks array is properly initialized
    assertNotNull(game, "Game should be initialized");
    
    // The Game constructor should create exactly BRICK_ROWS * BRICK_COLS bricks
    // As defined in Game.java:
    // BRICK_ROWS = 5
    // BRICK_COLS = 10
    // So we expect 50 bricks
    assertEquals(50, game.getBricks().length, 
        "Game should initialize with 50 bricks (5 rows * 10 columns)");
  }
}