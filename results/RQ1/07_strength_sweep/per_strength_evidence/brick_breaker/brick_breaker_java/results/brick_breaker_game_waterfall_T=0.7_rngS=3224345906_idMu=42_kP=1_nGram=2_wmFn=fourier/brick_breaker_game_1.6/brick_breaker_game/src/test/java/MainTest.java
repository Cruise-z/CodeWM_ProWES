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
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and the game can be started without throwing
   * exceptions. This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Create a new Main instance
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game should be initialized");
    
    // Verify that we can call start without throwing an exception
    assertDoesNotThrow(() -> main.game.start(), "Starting the game should not throw an exception");
  }

  /**
   * Tests a small core logic check: verifies that the Game object can be created and its
   * initialization logic runs correctly.
   */
  @Test
  public void testGameInitialization() {
    // Create a new Game instance
    Game game = new Game();
    
    // Verify that the paddle was initialized
    assertNotNull(game.paddle, "Paddle should be initialized");
    
    // Verify that the ball was initialized
    assertNotNull(game.ball, "Ball should be initialized");
    
    // Verify that the bricks array was initialized
    assertNotNull(game.bricks, "Bricks array should be initialized");
    
    // Verify that the bricks array has the correct length
    assertEquals(50, game.bricks.length, "Bricks array should have 50 elements");
    
    // Verify that bricks were initialized in the grid pattern
    assertNotNull(game.bricks[0], "First brick should be initialized");
    assertNotNull(game.bricks[49], "Last brick should be initialized");
    
    // Verify initial paddle position
    assertEquals(350.0, game.paddle.getX(), "Paddle X position should be initialized correctly");
    assertEquals(570.0, game.paddle.getY(), "Paddle Y position should be initialized correctly");
    
    // Verify initial ball position
    assertEquals(400.0, game.ball.getX(), "Ball X position should be initialized correctly");
    assertEquals(300.0, game.ball.getY(), "Ball Y position should be initialized correctly");
  }
}