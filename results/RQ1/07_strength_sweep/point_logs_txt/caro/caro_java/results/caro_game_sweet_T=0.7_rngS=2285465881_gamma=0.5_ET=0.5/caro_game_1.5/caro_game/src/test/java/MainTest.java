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

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the main game components can be instantiated
   * and the game can be started and ended without exceptions.
   */
  @Test
  public void testRuntimeWiring() {
    // Verify that we can create instances of all core classes
    Player player1 = new Player("Player 1");
    Player player2 = new Player("Player 2");
    Rules rules = new Rules();
    Game game = new Game();

    // Verify that the game can be started and ended without throwing exceptions
    game.startGame();
    game.endGame();

    // Verify player names are correctly set
    assertEquals("Player 1", player1.getName());
    assertEquals("Player 2", player2.getName());
  }

  /**
   * Tests one small core rule: validating that a move is valid when it's within
   * the board boundaries and the cell is empty.
   */
  @Test
  public void testValidMoveValidation() {
    Rules rules = new Rules();
    
    // Test a valid move at position (0, 0) which should be empty initially
    assertTrue(rules.isValidMove(0, 0));
    
    // Test a valid move at position (14, 14) which should also be empty initially
    assertTrue(rules.isValidMove(14, 14));
    
    // Test an invalid move outside the board boundaries
    assertFalse(rules.isValidMove(-1, 0));
    assertFalse(rules.isValidMove(0, -1));
    assertFalse(rules.isValidMove(15, 0));
    assertFalse(rules.isValidMove(0, 15));
    
    // Test placing a mark and then checking if the position is no longer valid
    rules.placeMark(0, 0, 'X');
    assertFalse(rules.isValidMove(0, 0));
  }
}