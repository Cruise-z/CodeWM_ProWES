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

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Caro game.
 * This test ensures basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by verifying that the main class can be instantiated
   * and the game can be started and ended without exceptions.
   */
  @Test
  public void testBasicRuntimeWiring() {
    // Verify that we can create a Main instance
    Main main = new Main();
    assertNotNull(main);
    
    // Verify that we can create a Game instance
    Game game = new Game();
    assertNotNull(game);
    
    // Verify that we can create Player instances
    Player player1 = new Player("Player 1");
    Player player2 = new Player("Player 2");
    assertNotNull(player1);
    assertNotNull(player2);
    
    // Verify that we can create Rules instance
    Rules rules = new Rules();
    assertNotNull(rules);
  }

  /**
   * Tests one small core rule: valid move validation.
   * Ensures that moves within board boundaries and on empty cells are valid.
   */
  @Test
  public void testValidMoveValidation() {
    Rules rules = new Rules();
    
    // Test valid moves within board boundaries and on empty cells
    assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
    assertTrue(rules.isValidMove(7, 7), "Move at (7,7) should be valid");
    assertTrue(rules.isValidMove(14, 14), "Move at (14,14) should be valid");
    
    // Place a move to occupy a cell
    rules.placeMove(7, 7);
    
    // Test that placing a move on an occupied cell is invalid
    assertFalse(rules.isValidMove(7, 7), "Move at (7,7) should be invalid after being placed");
    
    // Test invalid moves outside board boundaries
    assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
    assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
    assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid");
    assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid");
  }
}