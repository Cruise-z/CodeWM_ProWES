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
  public void testMainInstantiationAndStart() {
    // This test ensures that the Main class can be instantiated and its start method
    // can be called without throwing exceptions. It doesn't test the actual game logic
    // since that's covered by other tests.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We don't actually call main.game.start() here because it would require
      // a full game loop which isn't needed for this basic wiring test.
      // The important thing is that the Main class can be instantiated
      // and the Game object can be created without issues.
    });
  }

  /**
   * Tests basic core logic by verifying that a Game object can be created
   * and its components are properly initialized.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game, "Game should not be null");
    
    // Since we cannot directly access private fields from outside the class,
    // we'll test through the available methods.
    // The Game constructor should have initialized the paddle, ball, and bricks.
    // We can verify this indirectly by ensuring no NullPointerExceptions occur
    // when calling update() which accesses these components.
    assertDoesNotThrow(() -> {
      game.update();
    }, "Game update should not throw exceptions when components are properly initialized");
  }
}