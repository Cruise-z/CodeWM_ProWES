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
  public void testGameStartAndEnd() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game can be started without throwing exceptions
    game.startGame();
    
    // Verify that the game can be ended without throwing exceptions
    game.endGame();
  }

  /**
   * Tests the basic win condition checking logic.
   * This verifies one small core rule.
   */
  @Test
  public void testWinCondition() {
    // Create a new rules instance
    Rules rules = new Rules();
    
    // Test that initially, no one has won
    assertFalse(rules.checkWinCondition());
    
    // Place symbols to create a winning condition
    // Place four 'X' symbols in a row
    rules.placeSymbol(0, 0, 'X');
    rules.placeSymbol(0, 1, 'X');
    rules.placeSymbol(0, 2, 'X');
    rules.placeSymbol(0, 3, 'X');
    
    // Place a fifth 'X' symbol to win
    rules.placeSymbol(0, 4, 'X');
    
    // Verify that a win condition is detected
    assertTrue(rules.checkWinCondition());
  }
}