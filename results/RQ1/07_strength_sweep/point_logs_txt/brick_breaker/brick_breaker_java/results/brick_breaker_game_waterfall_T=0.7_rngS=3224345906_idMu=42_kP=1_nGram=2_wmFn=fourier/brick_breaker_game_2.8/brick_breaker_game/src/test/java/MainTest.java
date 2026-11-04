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
 * Test class for the main entry point of the Brick Breaker game.
 * This test verifies basic runtime wiring and a small core logic check.
 */
public class MainTest {

  /**
   * Tests that the main method can be invoked without throwing exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testMainMethodExecution() {
    // This test simply ensures that main() can be called without throwing exceptions
    // In a more comprehensive test suite, we might verify game state changes
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests a small core logic check: that the Game object can be instantiated
   * and that it has the expected number of bricks.
   */
  @Test
  public void testGameInitializationAndBrickCount() {
    // Create a game instance to verify initialization works
    Game game = new Game();
    
    // Verify that the game has the correct number of bricks
    // Based on the design, there should be 5 rows * 10 columns = 50 bricks
    assertNotNull(game);
    assertEquals(50, game.getBrickCount());
  }
}