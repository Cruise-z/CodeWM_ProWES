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

package com.caro.game;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main class can be instantiated and the game can be started and ended.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameLifecycle() {
    // Test that we can create a game instance
    Game game = new Game();
    assertNotNull(game);
    
    // Test that the game can be started and ended without exceptions
    assertDoesNotThrow(() -> {
      game.startGame();
      game.endGame();
    });
  }

  /**
   * Tests the basic functionality of the Rules class.
   * Specifically tests the isValidMove method with a valid move.
   */
  @Test
  public void testValidMove() {
    // Create a rules instance
    Rules rules = new Rules();
    
    // Test that a move at position (0,0) is valid
    assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
    
    // Test that a move at an occupied position is invalid
    rules.makeMove(0, 0, 'X');
    assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after being occupied");
  }
}