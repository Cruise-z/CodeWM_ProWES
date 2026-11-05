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
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the game can be started and ended without exceptions.
   */
  @Test
  public void testGameLifecycle() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game can be started and ended successfully
    game.startGame();
    game.endGame();
  }

  /**
   * Tests one small core rule: validating moves on the board.
   * Ensures that moves within bounds and on empty cells are valid.
   */
  @Test
  public void testValidMoveValidation() {
    // Create a new rules instance
    Rules rules = new Rules();
    
    // Test a valid move on an empty cell
    assertTrue("Move at (0,0) should be valid", rules.isValidMove(0, 0));
    
    // Test a valid move on another empty cell
    assertTrue("Move at (7,7) should be valid", rules.isValidMove(7, 7));
    
    // Place a stone at (0,0) to make it occupied
    rules.placeStone(0, 0);
    
    // Test that the previously valid move is now invalid
    assertFalse("Move at (0,0) should be invalid after placement", rules.isValidMove(0, 0));
    
    // Test an invalid move outside the board boundaries
    assertFalse("Move at (-1,0) should be invalid", rules.isValidMove(-1, 0));
    
    // Test another invalid move outside the board boundaries
    assertFalse("Move at (15,15) should be invalid", rules.isValidMove(15, 15));
  }
}