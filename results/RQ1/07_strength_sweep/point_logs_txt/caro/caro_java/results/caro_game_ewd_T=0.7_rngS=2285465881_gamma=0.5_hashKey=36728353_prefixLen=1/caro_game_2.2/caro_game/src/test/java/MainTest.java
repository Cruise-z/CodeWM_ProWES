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

package com.example.caro;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be started and ended without errors.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameLifecycle() {
    // Create a new game instance
    Game game = new Game();
    
    // Start the game
    game.startGame();
    
    // End the game
    game.endGame();
    
    // If we reach here without exceptions, the lifecycle test passes
    assertTrue(true);
  }

  /**
   * Tests the basic validity of moves according to game rules.
   * This verifies one small core rule.
   */
  @Test
  public void testValidMove() {
    // Create a new rules instance
    Rules rules = new Rules();
    
    // Create a move at position (0, 0) which should be valid initially
    Move move = new Move(0, 0);
    
    // Check if the move is valid
    boolean isValid = rules.isValidMove(move);
    
    // The move should be valid since the position is empty
    assertTrue("Move at (0,0) should be valid", isValid);
  }

  /**
   * Tests that an invalid move is correctly rejected.
   * This verifies one small core rule.
   */
  @Test
  public void testInvalidMove() {
    // Create a new rules instance
    Rules rules = new Rules();
    
    // Create a move at position (0, 0) which is invalid because it's outside the board
    Move move = new Move(-1, 0);
    
    // Check if the move is valid
    boolean isValid = rules.isValidMove(move);
    
    // The move should be invalid due to out-of-bounds coordinates
    assertFalse("Move at (-1,0) should be invalid", isValid);
  }
}