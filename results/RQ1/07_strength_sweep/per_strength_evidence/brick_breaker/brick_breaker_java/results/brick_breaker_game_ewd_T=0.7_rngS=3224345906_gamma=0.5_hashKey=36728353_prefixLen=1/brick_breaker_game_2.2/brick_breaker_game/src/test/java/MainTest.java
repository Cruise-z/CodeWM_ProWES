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
   * This verifies basic runtime wiring and setup.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Create an instance of Main
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game should be initialized");
    
    // Verify that the game is of the correct type
    assertTrue(main.game instanceof Game, "Game should be an instance of Game class");
  }

  /**
   * Tests a small core logic check to ensure the Game class initializes correctly.
   * Specifically checks that the Game initializes its components properly.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that the paddle is initialized
    assertNotNull(game.paddle, "Paddle should be initialized");
    
    // Verify that the ball is initialized
    assertNotNull(game.ball, "Ball should be initialized");
    
    // Verify that the bricks array is initialized
    assertNotNull(game.bricks, "Bricks array should be initialized");
    
    // Verify that the bricks array has the correct size
    assertEquals(50, game.bricks.length, "Bricks array should contain 50 bricks (10x5)");
    
    // Verify that the paddle has correct dimensions
    assertEquals(100, game.paddle.getWidth(), "Paddle width should be 100");
    assertEquals(15, game.paddle.getHeight(), "Paddle height should be 15");
    
    // Verify that the ball has correct properties
    assertEquals(10, game.ball.getRadius(), "Ball radius should be 10");
    assertEquals(400, game.ball.getX(), "Ball x position should be 400");
    assertEquals(300, game.ball.getY(), "Ball y position should be 300");
    
    // Verify that the ball has correct initial velocity
    assertEquals(3.0, game.ball.getDx(), "Ball dx should be 3.0");
    assertEquals(-3.0, game.ball.getDy(), "Ball dy should be -3.0");
  }
}