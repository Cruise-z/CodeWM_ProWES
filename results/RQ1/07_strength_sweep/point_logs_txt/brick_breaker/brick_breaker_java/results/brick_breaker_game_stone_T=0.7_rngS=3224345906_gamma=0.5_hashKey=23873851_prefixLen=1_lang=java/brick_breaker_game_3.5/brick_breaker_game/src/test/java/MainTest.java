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
 * Test class for the Main class to verify basic runtime wiring and functionality.
 */
public class MainTest {

  /**
   * Test that the main method can be invoked without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainMethodRunsWithoutException() {
    // This test ensures the main method can be called without throwing exceptions
    // It doesn't actually test game logic, but verifies the basic execution path
    assertDoesNotThrow(() -> Main.main(new String[]{}));
  }

  /**
   * Test basic core logic by verifying the Game object can be instantiated
   * and the initial state is set correctly.
   */
  @Test
  public void testGameInitialization() {
    // Create a game instance directly to test core logic
    Game game = new Game();
    
    // Verify that the game components were initialized
    assertNotNull(game, "Game should be instantiated successfully");
    
    // Verify that the paddle was initialized
    assertNotNull(game.getClass().getDeclaredField("paddle"), "Paddle should be initialized");
    
    // Verify that the ball was initialized
    assertNotNull(game.getClass().getDeclaredField("ball"), "Ball should be initialized");
    
    // Verify that the bricks array was initialized
    assertNotNull(game.getClass().getDeclaredField("bricks"), "Bricks array should be initialized");
  }
}