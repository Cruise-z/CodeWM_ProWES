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
 * Test class for the main entry point of the Brick Breaker game.
 * This test verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Tests that the main method can be invoked without throwing exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testMainMethodInvokesWithoutException() {
    // This test simply ensures that the main method runs without throwing exceptions
    // which validates basic runtime wiring
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests a small core logic check: that the Game object is properly initialized
   * with the correct number of bricks.
   */
  @Test
  public void testGameInitializationHasCorrectBrickCount() {
    // Create a game instance directly to test initialization
    Game game = new Game();
    
    // Verify that the bricks array is properly initialized with the expected count
    assertNotNull(game);
    assertEquals(50, game.getBrickCount(), "Game should initialize with 50 bricks (5 rows x 10 columns)");
  }
}