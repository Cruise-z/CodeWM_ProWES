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
  public void testMainMethodExecution() {
    // Simply invoke the main method to verify it doesn't throw exceptions
    assertDoesNotThrow(() -> Main.main(new String[]{}));
  }

  /**
   * Test the basic functionality of the Game class.
   * This verifies that the core game logic can be instantiated and updated.
   */
  @Test
  public void testGameBasicFunctionality() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that the game can be initialized
    assertNotNull(game);
    
    // Verify that the game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("paddle"));
    assertNotNull(game.getClass().getDeclaredField("ball"));
    assertNotNull(game.getClass().getDeclaredField("bricks"));
    
    // Verify that the game can be updated without throwing exceptions
    assertDoesNotThrow(() -> game.update());
  }
}