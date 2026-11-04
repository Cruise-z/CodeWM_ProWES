/*
 * Copyright 2023 Caro Game Authors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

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
   * Tests the basic runtime wiring by ensuring the game can be started and ended.
   */
  @Test
  public void testGameLifecycle() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game can be started and ended without exceptions
    game.startGame();
    game.endGame();
    
    // Verify that players and rules were properly initialized
    assertEquals("Player 1", game.getPlayer1().getName());
    assertEquals("Player 2", game.getPlayer2().getName());
  }

  /**
   * Tests one small core rule: valid move validation.
   * This ensures that the rules correctly validate moves on the board.
   */
  @Test
  public void testValidMoveValidation() {
    // Create a new rules instance
    Rules rules = new Rules();
    
    // Test valid moves within the board boundaries
    assertTrue(rules.isValidMove(0, 0));
    assertTrue(rules.isValidMove(7, 7));
    assertTrue(rules.isValidMove(14, 14));
    
    // Test invalid moves outside the board boundaries
    assertFalse(rules.isValidMove(-1, 0));
    assertFalse(rules.isValidMove(0, -1));
    assertFalse(rules.isValidMove(15, 0));
    assertFalse(rules.isValidMove(0, 15));
    
    // Test invalid moves on occupied cells
    rules.makeMove(0, 0); // Make a move at (0,0)
    assertFalse(rules.isValidMove(0, 0)); // Should fail since cell is occupied
  }
}