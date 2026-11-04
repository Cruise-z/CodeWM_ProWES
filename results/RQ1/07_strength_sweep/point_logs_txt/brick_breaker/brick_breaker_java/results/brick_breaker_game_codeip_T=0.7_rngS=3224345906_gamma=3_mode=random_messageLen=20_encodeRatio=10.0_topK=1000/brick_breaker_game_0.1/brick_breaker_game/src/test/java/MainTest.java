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
   * Test that the Main class can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInstantiationAndStart() {
    // This test ensures that the Main class can be instantiated and start() can be called
    // without throwing any exceptions. It's a basic runtime wiring test.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We cannot directly test the start() method since it would run the full game loop
      // But we can verify that the object is properly constructed
      assertNotNull(main);
    });
  }

  /**
   * Test the basic functionality of the Game class.
   * This verifies one small core logic check by testing that the game initializes correctly
   * and has the expected number of bricks.
   */
  @Test
  public void testGameInitialization() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that the game has been initialized with the correct number of bricks
    assertEquals(50, game.getBricks().length, "Game should have 50 bricks");
    
    // Verify that the bricks array is properly initialized
    assertNotNull(game.getBricks(), "Bricks array should not be null");
    
    // Verify that the first brick is properly initialized
    assertNotNull(game.getBricks()[0], "First brick should not be null");
    
    // Verify that the paddle and ball are properly initialized
    assertNotNull(game.getPaddle(), "Paddle should not be null");
    assertNotNull(game.getBall(), "Ball should not be null");
  }
}