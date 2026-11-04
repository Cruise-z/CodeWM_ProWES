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
   * Tests that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Create an instance of Main
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game should be initialized after Main construction");
    
    // Verify that the game can be started without throwing exceptions
    assertDoesNotThrow(() -> main.game.start(), 
        "Starting the game should not throw any exceptions");
  }

  /**
   * Tests core game logic by verifying that the game state is updated correctly.
   * This test checks one small core rule: that the game's update method executes without errors.
   */
  @Test
  public void testGameUpdateExecution() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game can be updated without throwing exceptions
    assertDoesNotThrow(() -> game.update(), 
        "Updating the game state should not throw any exceptions");
    
    // Verify that the game's components are properly initialized
    assertNotNull(game.paddle, "Paddle should be initialized");
    assertNotNull(game.ball, "Ball should be initialized");
    assertNotNull(game.bricks, "Bricks array should be initialized");
    
    // Verify that the bricks array has the correct size
    assertEquals(10, game.bricks.length, "Bricks array should have 10 elements");
    
    // Verify that all bricks are initialized
    for (Brick brick : game.bricks) {
      assertNotNull(brick, "Each brick in the array should be initialized");
    }
  }
}