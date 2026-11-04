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
 * Test class for the Main class.
 * This test verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInstantiationAndGameStart() {
    // Create Main instance - this should not throw any exceptions
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game should be initialized in Main");
    
    // Verify that we can call start() without throwing exceptions
    assertDoesNotThrow(() -> main.game.start(), 
        "Starting the game should not throw any exceptions");
  }

  /**
   * Tests a small core logic check: that the Game class initializes bricks correctly.
   * This verifies one small core rule check.
   */
  @Test
  public void testGameBrickInitialization() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that bricks array is initialized
    assertNotNull(game.bricks, "Bricks array should be initialized");
    
    // Verify that the correct number of bricks are created
    assertEquals(50, game.bricks.length, "Should have 50 bricks (5 rows * 10 columns)");
    
    // Verify that the first brick is properly initialized
    assertNotNull(game.bricks[0], "First brick should not be null");
    assertEquals(50, game.bricks[0].getX(), "First brick x coordinate should be 50");
    assertEquals(50, game.bricks[0].getY(), "First brick y coordinate should be 50");
    assertEquals(60, game.bricks[0].getWidth(), "First brick width should be 60");
    assertEquals(20, game.bricks[0].getHeight(), "First brick height should be 20");
    
    // Verify that the last brick is properly initialized
    assertNotNull(game.bricks[49], "Last brick should not be null");
    assertEquals(50 + 9 * (60 + 5), game.bricks[49].getX(), 
        "Last brick x coordinate should be calculated correctly");
    assertEquals(50 + 4 * (20 + 5), game.bricks[49].getY(), 
        "Last brick y coordinate should be calculated correctly");
    assertEquals(60, game.bricks[49].getWidth(), "Last brick width should be 60");
    assertEquals(20, game.bricks[49].getHeight(), "Last brick height should be 20");
  }
}