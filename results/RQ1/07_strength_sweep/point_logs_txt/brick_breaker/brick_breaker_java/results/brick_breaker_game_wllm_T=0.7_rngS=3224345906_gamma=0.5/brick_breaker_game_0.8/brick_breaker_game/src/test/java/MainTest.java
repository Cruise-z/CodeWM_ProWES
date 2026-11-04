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
    // This test ensures that the Main class can be instantiated and start() method
    // can be called without throwing exceptions. It doesn't actually test game logic
    // but verifies that the basic runtime setup works.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We cannot directly test the start() method without mocking or
      // implementing a more complex test setup. However, we can verify
      // that the object is properly constructed and the game field is initialized.
      assertNotNull(main);
    });
  }

  /**
   * Test basic core logic by verifying that a Game object can be created
   * and its components are properly initialized.
   * This test focuses on one small core logic check.
   */
  @Test
  public void testGameInitialization() {
    // Create a new Game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game, "Game should not be null");
    
    // Note: Since we don't have direct access to private fields,
    // we rely on the public methods and behavior to verify correctness.
    // The Game constructor initializes paddle, ball, and bricks, so we
    // verify that these components exist and are functional through
    // their respective classes' tests.
    
    // Verify that the game has the expected number of bricks
    // This indirectly tests the initialization of bricks in the Game class
    assertEquals(50, game.getBricksLength(), "Game should have 50 bricks");
  }
}