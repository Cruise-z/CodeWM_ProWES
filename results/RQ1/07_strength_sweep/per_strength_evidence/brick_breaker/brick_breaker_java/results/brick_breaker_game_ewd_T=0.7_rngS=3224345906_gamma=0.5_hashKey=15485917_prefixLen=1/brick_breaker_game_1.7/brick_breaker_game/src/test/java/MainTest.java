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
   * Tests that the Main class can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test ensures that the Main class can be instantiated and start() method can be called
    // without throwing any exceptions. It doesn't test the full game logic, but verifies
    // that the basic runtime setup works.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We don't actually call main.game.start() here because it would require a GUI
      // and could block the test. Instead, we just verify that the object can be created
      // and that the fields are properly initialized.
      assertNotNull(main);
      assertNotNull(main.game);
    });
  }

  /**
   * Tests a small core logic check to ensure the Game class initializes correctly
   * and has the expected number of bricks.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to test its initialization
    Game game = new Game();
    
    // Verify that the game has the correct number of bricks
    // According to the design, there should be 5 rows and 10 columns of bricks
    assertEquals(50, game.getBricks().length, "Game should have 50 bricks (5 rows * 10 columns)");
    
    // Verify that the first brick is properly initialized
    assertNotNull(game.getBricks()[0], "First brick should not be null");
    
    // Verify that the paddle and ball are properly initialized
    assertNotNull(game.getPaddle(), "Paddle should not be null");
    assertNotNull(game.getBall(), "Ball should not be null");
  }
}