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
   * Test that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Create Main instance
    Main main = new Main();
    
    // Verify that game field is properly initialized
    assertNotNull(main.game, "Game should be initialized");
    
    // Test that we can call start method without throwing exceptions
    assertDoesNotThrow(() -> main.game.start(), "Start method should not throw exceptions");
  }

  /**
   * Test basic core logic by verifying that Game can be instantiated and update method executes.
   * This test ensures one small core logic check passes.
   */
  @Test
  public void testGameUpdateLogic() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game.paddle, "Paddle should be initialized");
    assertNotNull(game.ball, "Ball should be initialized");
    assertNotNull(game.bricks, "Bricks array should be initialized");
    
    // Test that update method executes without throwing exceptions
    assertDoesNotThrow(() -> game.update(), "Update method should not throw exceptions");
    
    // Verify that bricks array has correct size
    assertEquals(10, game.bricks.length, "Bricks array should have 10 elements");
  }
}