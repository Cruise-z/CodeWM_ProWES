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
    // Create an instance of Main
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game should be initialized in Main");
    
    // Verify that we can call start() without throwing an exception
    assertDoesNotThrow(() -> main.game.start(), "Starting the game should not throw an exception");
  }

  /**
   * Tests a small core logic check by verifying that the Game object can be created
   * and has the correct number of bricks initialized.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that the paddle is properly initialized
    assertNotNull(game.paddle, "Paddle should be initialized in Game");
    
    // Verify that the ball is properly initialized
    assertNotNull(game.ball, "Ball should be initialized in Game");
    
    // Verify that the bricks array is properly initialized
    assertNotNull(game.bricks, "Bricks array should be initialized in Game");
    
    // Verify that the correct number of bricks is created
    assertEquals(10, game.bricks.length, "There should be exactly 10 bricks");
    
    // Verify that all bricks in the array are initialized (not null)
    for (int i = 0; i < game.bricks.length; i++) {
      assertNotNull(game.bricks[i], "Brick at index " + i + " should not be null");
    }
    
    // Verify that the game is not running initially
    assertFalse(game.isRunning, "Game should not be running initially");
  }
}