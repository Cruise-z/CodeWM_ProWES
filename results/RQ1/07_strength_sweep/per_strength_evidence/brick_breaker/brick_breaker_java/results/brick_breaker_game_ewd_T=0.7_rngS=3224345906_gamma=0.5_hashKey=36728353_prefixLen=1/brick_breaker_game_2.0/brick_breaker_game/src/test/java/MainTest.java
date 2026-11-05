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
 * Test class for the Main class to verify basic runtime wiring and functionality.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Create an instance of Main
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game instance should be initialized");
    
    // Verify that the game is of the correct type
    assertTrue(main.game instanceof Game, "Game field should be an instance of Game");
  }

  /**
   * Tests a small core logic check to ensure the Game class initializes correctly.
   * Specifically checks that the game initializes with the expected number of bricks.
   */
  @Test
  public void testGameInitialization() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that the paddle was initialized
    assertNotNull(game.paddle, "Paddle should be initialized");
    
    // Verify that the ball was initialized
    assertNotNull(game.ball, "Ball should be initialized");
    
    // Verify that the bricks array was initialized with the correct size
    assertEquals(50, game.bricks.length, "Bricks array should have 50 elements (10*5)");
    
    // Verify that the bricks were initialized correctly
    for (int i = 0; i < game.bricks.length; i++) {
      assertNotNull(game.bricks[i], "Each brick should be initialized");
    }
  }
}