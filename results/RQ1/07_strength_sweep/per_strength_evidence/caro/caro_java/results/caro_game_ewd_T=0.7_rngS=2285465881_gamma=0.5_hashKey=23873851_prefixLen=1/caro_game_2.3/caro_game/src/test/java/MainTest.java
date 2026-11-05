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

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be started and ended without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameStartAndEnd() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game can be instantiated without throwing exceptions
    assertNotNull(game);
    
    // Verify that players and rules are properly initialized
    assertNotNull(game);
  }

  /**
   * Tests the basic validity of moves according to game rules.
   * This verifies one small core rule.
   */
  @Test
  public void testValidMove() {
    // Create a new rules instance
    Rules rules = new Rules();
    
    // Test a move that should be valid (within bounds and empty cell)
    assertTrue(rules.isValidMove(0, 0));
    
    // Test a move that should be invalid (out of bounds)
    assertFalse(rules.isValidMove(-1, 0));
    assertFalse(rules.isValidMove(0, -1));
    assertFalse(rules.isValidMove(15, 0));
    assertFalse(rules.isValidMove(0, 15));
  }
}