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
    
    // Start the game (this should not throw any exceptions)
    game.startGame();
    
    // End the game (this should not throw any exceptions)
    game.endGame();
  }

  /**
   * Tests the basic win condition checking functionality.
   * This verifies one small core rule.
   */
  @Test
  public void testWinCondition() {
    // Create a new rules instance
    Rules rules = new Rules();
    
    // Place winning marks for player 'X' horizontally
    rules.placeMark(0, 0, 'X');
    rules.placeMark(0, 1, 'X');
    rules.placeMark(0, 2, 'X');
    rules.placeMark(0, 3, 'X');
    rules.placeMark(0, 4, 'X');
    
    // Check if player 'X' has won
    assertTrue(rules.checkWinCondition('X'));
    
    // Place a mark for player 'O' that doesn't complete a line
    rules.placeMark(1, 0, 'O');
    
    // Check that player 'O' hasn't won yet
    assertFalse(rules.checkWinCondition('O'));
  }
}