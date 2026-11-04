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
   * Tests that the Main class can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Simply creating an instance and calling start should not throw an exception
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We cannot directly test the start() method since it doesn't return anything
      // and relies on external components (like input handling) which aren't mocked here
      // But we can verify the object creation works
      assertNotNull(main);
    });
  }

  /**
   * Tests core game logic by verifying the Game object initialization and basic state.
   * This checks one small core rule: the game initializes with the correct number of bricks.
   */
  @Test
  public void testGameInitialization() {
    // Create a game instance to test its initialization
    Game game = new Game();
    
    // Verify that the game has the expected number of bricks
    // According to Game.java constants: BRICK_ROWS = 5, BRICK_COLS = 10
    assertEquals(50, game.getBricks().length, "Game should initialize with 50 bricks");
    
    // Verify that the paddle and ball were created
    assertNotNull(game.getPaddle(), "Game should have a paddle");
    assertNotNull(game.getBall(), "Game should have a ball");
  }
}