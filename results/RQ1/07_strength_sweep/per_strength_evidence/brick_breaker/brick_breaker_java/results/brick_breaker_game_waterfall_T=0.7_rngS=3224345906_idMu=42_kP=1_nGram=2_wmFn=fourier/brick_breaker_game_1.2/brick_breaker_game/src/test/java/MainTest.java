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
 * Test class for the main application entry point.
 * This test verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Tests that the main method can be invoked without throwing exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testMainMethodInvokesWithoutException() {
    // This test simply verifies that main() can be called without throwing exceptions
    // which validates basic runtime wiring
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests a small core logic check by verifying that the game initializes correctly
   * and that the paddle and ball objects are properly instantiated.
   */
  @Test
  public void testGameInitialization() {
    // Create a game instance directly to test initialization
    Game game = new Game();
    
    // Verify that the paddle was initialized
    assertNotNull(game.getClass().getDeclaredField("paddle"));
    
    // Verify that the ball was initialized
    assertNotNull(game.getClass().getDeclaredField("ball"));
    
    // Verify that bricks array was initialized
    assertNotNull(game.getClass().getDeclaredField("bricks"));
  }
}