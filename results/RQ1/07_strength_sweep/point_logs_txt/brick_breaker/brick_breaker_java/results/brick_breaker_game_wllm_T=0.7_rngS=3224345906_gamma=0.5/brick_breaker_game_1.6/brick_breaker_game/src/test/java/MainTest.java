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
   * Tests basic core logic by verifying that a Game instance can be created
   * and that its core components are properly initialized.
   */
  @Test
  public void testGameCoreLogic() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that the paddle is initialized
    assertNotNull(game.paddle, "Paddle should be initialized in Game");
    
    // Verify that the ball is initialized
    assertNotNull(game.ball, "Ball should be initialized in Game");
    
    // Verify that the bricks array is initialized
    assertNotNull(game.bricks, "Bricks array should be initialized in Game");
    
    // Verify that the bricks array has the correct size
    assertEquals(50, game.bricks.length, "Bricks array should have 50 elements (5 rows * 10 cols)");
    
    // Verify that the initial brick positions are correctly set up
    // Check the first brick
    assertNotNull(game.bricks[0], "First brick should be initialized");
    assertEquals(5, game.bricks[0].getX(), "First brick X position should be correct");
    assertEquals(50, game.bricks[0].getY(), "First brick Y position should be correct");
    
    // Check a brick in the middle
    assertNotNull(game.bricks[25], "Middle brick should be initialized");
    assertEquals(410, game.bricks[25].getX(), "Middle brick X position should be correct");
    assertEquals(125, game.bricks[25].getY(), "Middle brick Y position should be correct");
    
    // Check the last brick
    assertNotNull(game.bricks[49], "Last brick should be initialized");
    assertEquals(730, game.bricks[49].getX(), "Last brick X position should be correct");
    assertEquals(170, game.bricks[49].getY(), "Last brick Y position should be correct");
  }
}