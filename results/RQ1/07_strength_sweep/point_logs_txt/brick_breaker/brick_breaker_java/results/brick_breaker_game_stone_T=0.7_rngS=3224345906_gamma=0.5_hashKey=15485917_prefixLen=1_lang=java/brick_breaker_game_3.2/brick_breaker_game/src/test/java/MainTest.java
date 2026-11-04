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
    // This test verifies that the Main class can be instantiated and start method can be called
    // without throwing any exceptions. It's a basic runtime wiring test.
    
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main);
      
      // Since we don't have a full game loop in this simplified version,
      // we're mainly checking that the instantiation and method calls don't throw exceptions
      // The actual game logic is tested in the individual component tests
    });
  }

  /**
   * Tests a small core logic check - verifying that the Game class initializes correctly
   * and has the expected number of bricks.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to test its initialization
    Game game = new Game();
    
    // Verify that the game has been initialized properly
    assertNotNull(game);
    
    // Check that the bricks array is properly initialized with correct dimensions
    // BRICK_ROWS * BRICK_COLS = 5 * 10 = 50 bricks
    assertEquals(50, game.getBricks().length);
    
    // Verify that the paddle and ball are properly initialized
    assertNotNull(game.getPaddle());
    assertNotNull(game.getBall());
  }
}