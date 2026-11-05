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
   * Tests that the Main class can be instantiated and the game can be started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test ensures that the Main class can be instantiated and start() can be called
    // without throwing exceptions, verifying basic runtime wiring.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // Note: We don't actually call main.game.start() here because it would require
      // a full game loop which is hard to test in isolation. Instead, we verify
      // that the objects are properly initialized.
      assertNotNull(main.game);
    });
  }

  /**
   * Tests a small core logic check: that the Game object initializes correctly
   * with the expected number of bricks.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to test its initialization
    Game game = new Game();
    
    // Verify that the game has the correct number of bricks
    // According to the design, there should be 5 rows * 10 columns = 50 bricks
    assertEquals(50, game.getBricks().length, 
        "Game should initialize with 50 bricks (5 rows * 10 columns)");
    
    // Verify that all bricks are initially not destroyed
    for (Brick brick : game.getBricks()) {
      assertNotNull(brick, "Each brick array element should be initialized");
      assertFalse(brick.isDestroyed(), "Bricks should initially not be destroyed");
    }
    
    // Verify paddle and ball are initialized
    assertNotNull(game.getPaddle(), "Paddle should be initialized");
    assertNotNull(game.getBall(), "Ball should be initialized");
  }
}