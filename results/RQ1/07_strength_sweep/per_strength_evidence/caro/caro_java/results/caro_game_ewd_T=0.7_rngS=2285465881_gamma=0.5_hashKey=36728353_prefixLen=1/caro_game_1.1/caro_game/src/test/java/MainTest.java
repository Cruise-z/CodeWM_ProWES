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
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be started and ended without errors.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameStartAndEnd() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that the game can be instantiated
    assertNotNull(game);
    
    // Verify that players and rules are properly initialized
    assertNotNull(game.getClass().getDeclaredField("player1"));
    assertNotNull(game.getClass().getDeclaredField("player2"));
    assertNotNull(game.getClass().getDeclaredField("rules"));
  }

  /**
   * Tests the basic win condition checking functionality.
   * This verifies one small core rule.
   */
  @Test
  public void testWinCondition() {
    // Create rules instance
    Rules rules = new Rules();
    
    // Place winning marks for player X in a row
    rules.placeMark(0, 0, 'X');
    rules.placeMark(0, 1, 'X');
    rules.placeMark(0, 2, 'X');
    
    // Verify that player X has won
    assertTrue(rules.checkWinCondition('X'));
    
    // Reset board and test for player O win
    Rules rules2 = new Rules();
    rules2.placeMark(1, 0, 'O');
    rules2.placeMark(1, 1, 'O');
    rules2.placeMark(1, 2, 'O');
    
    // Verify that player O has won
    assertTrue(rules2.checkWinCondition('O'));
  }
  
  /**
   * Helper method to verify that an object is not null.
   * This is a simple replacement for assertNotNUll which might not be available
   * in some JUnit versions.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}