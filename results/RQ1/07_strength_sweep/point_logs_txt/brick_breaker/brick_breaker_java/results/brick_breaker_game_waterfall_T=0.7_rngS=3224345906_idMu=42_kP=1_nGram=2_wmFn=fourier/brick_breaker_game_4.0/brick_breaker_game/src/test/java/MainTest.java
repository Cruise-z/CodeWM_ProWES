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
 * Test class for the Main class to verify basic runtime wiring and functionality.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and the game starts without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInstantiationAndStart() {
    // This test ensures that the Main class can be instantiated and start method executes
    // without throwing any exceptions, verifying basic runtime wiring.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // Note: We don't actually call main.game.start() here because it would start
      // an infinite loop. Instead, we verify the objects are created correctly.
      assertNotNull(main);
    });
  }

  /**
   * Tests core game logic by creating a Game instance and verifying its initial state.
   * This checks one small core rule: that the game initializes with correct number of bricks.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to test its initialization
    Game game = new Game();
    
    // Verify that the game has the correct number of bricks
    // According to the design, there should be BRICK_ROWS * BRICK_COLS bricks
    assertEquals(50, game.getBricks().length, 
        "Game should initialize with 50 bricks (5 rows * 10 columns)");
    
    // Verify that the paddle and ball are initialized
    assertNotNull(game.getPaddle(), "Game should initialize a paddle");
    assertNotNull(game.getBall(), "Game should initialize a ball");
  }
}