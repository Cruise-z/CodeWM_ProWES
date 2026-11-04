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
   * Tests that the Main class can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Create an instance of Main
    Main main = new Main();
    
    // Verify that the game field is initialized
    assertNotNull(main.game, "Game should be initialized in Main");
    
    // Verify that the game is of the correct type
    assertTrue(main.game instanceof Game, "Game field should be an instance of Game");
  }

  /**
   * Tests basic core logic by verifying that the Game object can be created
   * and that its core components are properly initialized.
   */
  @Test
  public void testGameCoreInitialization() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that paddle is initialized
    assertNotNull(game.paddle, "Paddle should be initialized in Game");
    
    // Verify that ball is initialized
    assertNotNull(game.ball, "Ball should be initialized in Game");
    
    // Verify that bricks array is initialized
    assertNotNull(game.bricks, "Bricks array should be initialized in Game");
    
    // Verify that bricks array has the expected size
    assertEquals(50, game.bricks.length, "Bricks array should have 50 elements (5 rows * 10 cols)");
    
    // Verify that the initial brick positions are correct
    // First brick should be at (5, 5) due to spacing
    assertNotNull(game.bricks[0], "First brick should be initialized");
    assertEquals(5, game.bricks[0].getX(), "First brick X position should be 5");
    assertEquals(5, game.bricks[0].getY(), "First brick Y position should be 5");
    
    // Verify that the last brick is positioned correctly
    assertNotNull(game.bricks[game.bricks.length - 1], "Last brick should be initialized");
    assertEquals(760, game.bricks[game.bricks.length - 1].getX(), 
        "Last brick X position should be 760");
    assertEquals(105, game.bricks[game.bricks.length - 1].getY(), 
        "Last brick Y position should be 105");
  }
}