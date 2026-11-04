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
  public void testMainInstantiationAndStart() {
    // Create an instance of Main
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game should be initialized in Main");
    
    // Verify that the game is of the correct type
    assertTrue(main.game instanceof Game, "Game should be an instance of Game class");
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
    assertNotNull(game.paddle, "Paddle should be initialized in Game");
    
    // Verify that the ball is properly initialized
    assertNotNull(game.ball, "Ball should be initialized in Game");
    
    // Verify that the bricks array is properly initialized
    assertNotNull(game.bricks, "Bricks array should be initialized in Game");
    
    // Verify that the bricks array has the correct size
    assertEquals(50, game.bricks.length, "Bricks array should have 50 elements (5 rows * 10 columns)");
    
    // Verify that the initial brick positions are correct
    // First brick should be at (50, 50) according to the constants
    Brick firstBrick = game.bricks[0];
    assertNotNull(firstBrick, "First brick should not be null");
    assertEquals(50, firstBrick.getX(), "First brick X position should be 50");
    assertEquals(50, firstBrick.getY(), "First brick Y position should be 50");
    
    // Verify that the initial paddle position is correct
    assertEquals(350, game.paddle.getX(), "Paddle X position should be 350 (centered)");
    assertEquals(550, game.paddle.getY(), "Paddle Y position should be 550 (bottom of screen)");
    assertEquals(100, game.paddle.getWidth(), "Paddle width should be 100");
    assertEquals(10, game.paddle.getHeight(), "Paddle height should be 10");
    
    // Verify that the initial ball position is correct
    assertEquals(400, game.ball.getX(), "Ball X position should be 400 (centered)");
    assertEquals(300, game.ball.getY(), "Ball Y position should be 300 (centered)");
    assertEquals(10, game.ball.getSize(), "Ball size should be 10");
  }
}