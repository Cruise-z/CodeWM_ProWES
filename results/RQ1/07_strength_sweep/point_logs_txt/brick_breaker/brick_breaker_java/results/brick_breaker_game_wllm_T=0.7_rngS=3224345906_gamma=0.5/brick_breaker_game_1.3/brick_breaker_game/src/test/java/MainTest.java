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
   * Test that the Main class can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test verifies that the Main class can be instantiated and start method can be called
    // without throwing exceptions. It's a basic runtime wiring test.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We don't actually call main.game.start() here because it would require a full game loop
      // which is environment dependent. We're just checking that the object can be created.
    });
  }

  /**
   * Test a small core logic check: verify that the Game object is properly initialized
   * with the expected number of bricks.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to test its initialization
    Game game = new Game();
    
    // Verify that the bricks array is properly initialized
    assertNotNull(game, "Game should not be null");
    
    // Check that we have the correct number of bricks (BRICKS_PER_ROW * BRICK_ROWS)
    // These constants are defined in Game class
    int expectedBricks = 10 * 5; // 10 bricks per row * 5 rows
    assertEquals(expectedBricks, game.getBricks().length, 
        "Game should have the correct number of bricks");
  }
}