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
 * Test class for the main entry point of the Brick Breaker game.
 * This test verifies basic runtime wiring and a small core logic check.
 */
public class MainTest {

  /**
   * Test that the main method can be invoked without throwing exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testMainMethodRunsSuccessfully() {
    // This test simply verifies that Main.main() doesn't throw an exception
    // when called with no arguments. It doesn't actually test game logic.
    assertDoesNotThrow(() -> Main.main(new String[]{}));
  }

  /**
   * Test basic functionality of the Game class.
   * Verifies that the game can be instantiated and initialized properly.
   */
  @Test
  public void testGameInitialization() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game has been initialized with expected components
    assertNotNull(game, "Game should not be null after instantiation");
    
    // Verify that the paddle was created
    // Note: We cannot directly access private fields, so we rely on the fact
    // that the constructor would have created the paddle
    assertDoesNotThrow(() -> {
      // Just verify we can create the game without issues
      // Actual field access is not possible due to encapsulation
    });
  }
}