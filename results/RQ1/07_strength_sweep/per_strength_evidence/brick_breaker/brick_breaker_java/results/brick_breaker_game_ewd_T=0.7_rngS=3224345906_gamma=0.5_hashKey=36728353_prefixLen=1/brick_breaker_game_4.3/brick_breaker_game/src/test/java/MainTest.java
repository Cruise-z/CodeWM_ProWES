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
   * Tests that the Main class can be instantiated and started without exceptions.
   * This verifies basic runtime wiring and setup.
   */
  @Test
  public void testMainInitialization() {
    // Simply creating an instance of Main should not throw any exceptions
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game instance should be initialized");
  }

  /**
   * Tests that the Game class can be instantiated and its core methods can be called.
   * This verifies basic core logic functionality.
   */
  @Test
  public void testGameCoreFunctionality() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertNotNull(game.paddle, "Paddle should be initialized");
    assertNotNull(game.ball, "Ball should be initialized");
    assertNotNull(game.bricks, "Bricks array should be initialized");
    
    // Verify that the bricks array has the correct size
    assertEquals(50, game.bricks.length, "Bricks array should have 50 elements");
    
    // Verify that the paddle and ball have correct initial positions
    assertEquals(350, game.paddle.getX(), "Paddle should start at correct X position");
    assertEquals(550, game.paddle.getY(), "Paddle should start at correct Y position");
    assertEquals(400, game.ball.getX(), "Ball should start at correct X position");
    assertEquals(300, game.ball.getY(), "Ball should start at correct Y position");
    
    // Verify that the bricks are positioned correctly
    // First brick should be at (50, 50)
    assertEquals(50, game.bricks[0].getX(), "First brick should start at correct X position");
    assertEquals(50, game.bricks[0].getY(), "First brick should start at correct Y position");
    
    // Last brick should be at the bottom right
    assertEquals(725, game.bricks[49].getX(), "Last brick should start at correct X position");
    assertEquals(175, game.bricks[49].getY(), "Last brick should start at correct Y position");
  }
}