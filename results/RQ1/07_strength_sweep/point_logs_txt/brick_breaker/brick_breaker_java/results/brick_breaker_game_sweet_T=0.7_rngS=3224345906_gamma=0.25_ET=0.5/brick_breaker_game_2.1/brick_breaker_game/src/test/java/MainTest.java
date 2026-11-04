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
   * Test that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Create an instance of Main
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game instance should be initialized");
    
    // Verify that we can call start() without throwing an exception
    assertDoesNotThrow(() -> main.game.start(), "Start method should not throw an exception");
  }

  /**
   * Test basic core logic by verifying that the Game object can be created and updated.
   * This test checks one small core rule: that the game state can be updated.
   */
  @Test
  public void testGameUpdateFunctionality() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that the game can be updated without throwing an exception
    assertDoesNotThrow(() -> game.update(), "Update method should not throw an exception");
    
    // Verify that the game's paddle, ball, and bricks are properly initialized
    assertNotNull(game, "Game instance should not be null");
    assertNotNull(game.paddle, "Paddle should be initialized");
    assertNotNull(game.ball, "Ball should be initialized");
    assertNotNull(game.bricks, "Bricks array should be initialized");
    
    // Verify that the bricks array has the correct size
    assertEquals(50, game.bricks.length, "Bricks array should have 50 elements (5 rows * 10 cols)");
  }
}