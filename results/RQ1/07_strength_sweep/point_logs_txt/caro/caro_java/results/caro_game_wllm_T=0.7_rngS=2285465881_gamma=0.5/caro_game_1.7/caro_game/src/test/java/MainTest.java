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
   * This validates the integration between Main, Game, Player, and Rules classes.
   */
  @Test
  public void testGameLifecycle() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that players and rules are properly initialized
    assertNotNull(game);
    assertNotNull(game.getPlayer1());
    assertNotNull(game.getPlayer2());
    assertNotNull(game.getRules());
    
    // Start the game
    game.startGame();
    
    // End the game
    game.endGame();
  }

  /**
   * Tests a small core rule: validating that a move is valid when the cell is empty.
   * This ensures the Rules class correctly identifies valid moves.
   */
  @Test
  public void testValidMoveOnEmptyCell() {
    // Create a new rules instance
    Rules rules = new Rules();
    
    // Test that a move at position (0, 0) is valid when the cell is empty
    assertTrue(rules.isValidMove(0, 0));
    
    // Place a piece at position (0, 0)
    assertTrue(rules.placePiece(0, 0));
    
    // Test that a move at the same position is now invalid because it's occupied
    assertFalse(rules.isValidMove(0, 0));
  }
  
  /**
   * Helper method to verify that an object is not null.
   * This is a simple replacement for Assert.assertNotNull which might not be available
   * in older JUnit versions.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}