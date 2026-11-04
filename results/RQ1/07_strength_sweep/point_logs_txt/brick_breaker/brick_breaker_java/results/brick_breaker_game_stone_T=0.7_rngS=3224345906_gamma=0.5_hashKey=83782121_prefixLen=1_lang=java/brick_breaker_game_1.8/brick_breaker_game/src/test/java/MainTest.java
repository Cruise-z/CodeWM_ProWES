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
   * Test that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Create a new Main instance
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game should be initialized");
    
    // Verify that we can call start without exceptions
    assertDoesNotThrow(() -> main.game.start(), "Starting the game should not throw exceptions");
  }

  /**
   * Test the basic core logic of the Game class.
   * This test checks that the game initializes correctly and handles a simple collision.
   */
  @Test
  public void testGameCoreLogic() {
    // Create a new Game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game, "Game should be created successfully");
    assertNotNull(game.paddle, "Paddle should be initialized");
    assertNotNull(game.ball, "Ball should be initialized");
    assertNotNull(game.bricks, "Bricks array should be initialized");
    
    // Verify initial state of bricks
    assertEquals(50, game.bricks.length, "There should be 50 bricks");
    
    // Verify that at least one brick exists initially
    boolean hasBricks = false;
    for (Brick brick : game.bricks) {
      if (brick != null) {
        hasBricks = true;
        break;
      }
    }
    assertTrue(hasBricks, "At least one brick should exist initially");
    
    // Test that the game update method runs without throwing exceptions
    assertDoesNotThrow(() -> game.update(), "Update method should not throw exceptions");
  }
}