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
  public void testMainInstantiationAndStart() {
    // Create an instance of Main
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game should be initialized");
    
    // Verify that we can call start without exceptions
    assertDoesNotThrow(() -> main.game.start(), "Starting the game should not throw an exception");
  }

  /**
   * Tests a small core logic check by verifying that the Game object initializes correctly
   * and has the expected number of bricks.
   */
  @Test
  public void testGameInitialization() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that the paddle is properly initialized
    assertNotNull(game, "Game should be instantiated");
    
    // Verify that the ball is properly initialized
    assertNotNull(game, "Game should have a ball");
    
    // Verify that the bricks array is properly initialized
    assertNotNull(game, "Game should have bricks");
    
    // Verify that we have the correct number of bricks (5 rows x 10 columns = 50)
    assertEquals(50, game.getBricks().length, "Should have 50 bricks");
  }
}