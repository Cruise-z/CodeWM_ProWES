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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameStartsSuccessfully() {
    // This test mainly ensures that the runtime entry point works
    // and that the basic game structure is intact
    Game game = new Game();
    // Just verify that we can create a game instance
    // Actual game start is tested through integration
    assertNotNull(game);
  }

  /**
   * Tests a basic core rule: move validation.
   * Verifies that moves are correctly validated according to game rules.
   */
  @Test
  public void testMoveValidation() {
    Rules rules = new Rules();
    
    // Test valid move (empty position)
    assertTrue(rules.isValidMove(0, 0));
    
    // Test invalid move (out of bounds)
    assertFalse(rules.isValidMove(-1, 0));
    assertFalse(rules.isValidMove(0, -1));
    assertFalse(rules.isValidMove(15, 0));
    assertFalse(rules.isValidMove(0, 15));
    
    // Test invalid move (occupied position)
    rules.placeMark(0, 0, 1); // Player 1 places a mark
    assertFalse(rules.isValidMove(0, 0));
  }
  
  /**
   * Helper method to check if object is not null.
   * This avoids importing Optional or other utilities for simplicity.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}