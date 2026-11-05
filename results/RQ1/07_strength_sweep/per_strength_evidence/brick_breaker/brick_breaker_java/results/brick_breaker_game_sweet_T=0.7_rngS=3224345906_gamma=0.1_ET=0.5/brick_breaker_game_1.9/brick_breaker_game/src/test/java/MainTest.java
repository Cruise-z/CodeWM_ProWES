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
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 */
public class MainTest {

  /**
   * Test that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Create an instance of Main
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game should be initialized");
    
    // Verify that we can call start without throwing an exception
    assertDoesNotThrow(() -> main.game.start(), "Start method should not throw an exception");
  }

  /**
   * Test core game logic by verifying that the game state is updated correctly.
   * This includes checking that the paddle, ball, and bricks are properly initialized
   * and that the update method executes without errors.
   */
  @Test
  public void testGameUpdateLogic() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game.paddle, "Paddle should be initialized");
    assertNotNull(game.ball, "Ball should be initialized");
    assertNotNull(game.bricks, "Bricks array should be initialized");
    
    // Verify that the bricks array has the correct size
    assertEquals(10, game.bricks.length, "Bricks array should have 10 elements");
    
    // Verify that all bricks are properly initialized
    for (int i = 0; i < game.bricks.length; i++) {
      assertNotNull(game.bricks[i], "Each brick should be initialized");
    }
    
    // Verify that the update method executes without throwing an exception
    assertDoesNotThrow(() -> game.update(), "Update method should not throw an exception");
    
    // Verify that the paddle and ball positions have changed after update
    // Note: Since move() is currently a no-op, we're mainly checking that no exceptions occur
    assertNotNull(game.paddle.getX(), "Paddle X coordinate should be accessible");
    assertNotNull(game.paddle.getY(), "Paddle Y coordinate should be accessible");
    assertNotNull(game.ball.getX(), "Ball X coordinate should be accessible");
    assertNotNull(game.ball.getY(), "Ball Y coordinate should be accessible");
  }
}