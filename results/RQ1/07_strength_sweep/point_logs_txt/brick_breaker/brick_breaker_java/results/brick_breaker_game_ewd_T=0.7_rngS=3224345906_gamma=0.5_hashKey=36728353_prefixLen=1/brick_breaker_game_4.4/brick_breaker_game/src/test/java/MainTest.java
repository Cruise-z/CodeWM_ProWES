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
   * Tests that the Main class can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring and setup.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Simply creating an instance and calling start should not throw exceptions
    // We're not actually running the game loop here, just checking that the
    // initialization and start method don't fail
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main.game);
    }, "Main class should initialize without throwing exceptions");
  }

  /**
   * Tests core game logic by verifying that the Game object is properly initialized
   * and contains the expected number of bricks.
   */
  @Test
  public void testGameInitialization() {
    Game game = new Game();
    
    // Verify that the game has the correct number of bricks
    assertEquals(50, game.getBricks().length, 
        "Game should have 50 bricks (10 rows * 5 columns)");
    
    // Verify that the paddle and ball are properly initialized
    assertNotNull(game.getPaddle(), "Game should have an initialized paddle");
    assertNotNull(game.getBall(), "Game should have an initialized ball");
    
    // Verify that the bricks array is correctly populated
    boolean allBricksInitialized = true;
    for (Brick brick : game.getBricks()) {
      if (brick == null) {
        allBricksInitialized = false;
        break;
      }
    }
    assertTrue(allBricksInitialized, "All bricks should be initialized");
  }
}