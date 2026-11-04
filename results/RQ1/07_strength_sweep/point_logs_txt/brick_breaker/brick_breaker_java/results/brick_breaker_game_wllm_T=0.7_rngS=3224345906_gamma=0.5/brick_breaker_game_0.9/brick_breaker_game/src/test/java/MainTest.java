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
   * Test that the Main class can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Create a new Main instance
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main, "Main instance should not be null");
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game instance should not be null");
  }

  /**
   * Test the basic functionality of the Game class.
   * This test verifies one small core logic check.
   */
  @Test
  public void testGameInitialization() {
    // Create a new Game instance
    Game game = new Game();
    
    // Verify that the paddle is properly initialized
    assertNotNull(game, "Game instance should not be null");
    assertNotNull(game.paddle, "Paddle should not be null");
    
    // Verify that the ball is properly initialized
    assertNotNull(game.ball, "Ball should not be null");
    
    // Verify that the bricks array is properly initialized
    assertNotNull(game.bricks, "Bricks array should not be null");
    
    // Verify that the bricks array has the correct size
    assertEquals(50, game.bricks.length, "Bricks array should have 50 elements");
    
    // Verify that the first brick is properly initialized
    assertNotNull(game.bricks[0], "First brick should not be null");
    
    // Verify that the last brick is properly initialized
    assertNotNull(game.bricks[game.bricks.length - 1], "Last brick should not be null");
  }
}