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
 * This test verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Test that the Main class can be instantiated and run without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInstantiationAndExecution() {
    // Simply creating an instance and calling main should not throw an exception
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Test the core game logic by verifying the initial state of game components.
   * This checks one small core rule: that the game initializes with the correct number of bricks.
   */
  @Test
  public void testGameInitialization() {
    // Create a game instance directly to test its initialization
    Game game = new Game();
    
    // Verify that the game has the expected number of bricks
    // According to the Game class constants: BRICK_ROWS = 5, BRICK_COLS = 10
    assertEquals(50, game.getBricks().length, "Game should initialize with 50 bricks");
    
    // Verify that the first brick is initialized correctly
    Brick firstBrick = game.getBricks()[0];
    assertNotNull(firstBrick, "First brick should not be null");
    
    // Verify that the paddle is initialized
    assertNotNull(game.getPaddle(), "Paddle should be initialized");
    
    // Verify that the ball is initialized
    assertNotNull(game.getBall(), "Ball should be initialized");
  }
}