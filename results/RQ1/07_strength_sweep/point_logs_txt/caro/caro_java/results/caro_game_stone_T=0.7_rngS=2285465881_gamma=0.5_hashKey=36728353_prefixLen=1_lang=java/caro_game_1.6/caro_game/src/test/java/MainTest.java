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

package test.java;

import static org.junit.jupiter.api.Assertions.*;

import main.java.Game;
import main.java.Main;
import main.java.Player;
import main.java.Rules;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the Main class can be instantiated
   * and the game can be started without exceptions.
   */
  @Test
  public void testRuntimeWiring() {
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main);
    });
  }

  /**
   * Tests one small core rule: validating a move at the center of the board.
   * This ensures the Rules class correctly identifies valid moves.
   */
  @Test
  public void testValidMoveAtCenter() {
    Rules rules = new Rules();
    assertTrue(rules.isValidMove(7, 7), "Move at center (7,7) should be valid");
  }

  /**
   * Tests that a move outside the board boundaries is invalid.
   */
  @Test
  public void testInvalidMoveOutsideBoard() {
    Rules rules = new Rules();
    assertFalse(rules.isValidMove(-1, 5), "Move at (-1,5) should be invalid");
    assertFalse(rules.isValidMove(15, 5), "Move at (15,5) should be invalid");
    assertFalse(rules.isValidMove(5, -1), "Move at (5,-1) should be invalid");
    assertFalse(rules.isValidMove(5, 15), "Move at (5,15) should be invalid");
  }

  /**
   * Tests that a move on an occupied cell is invalid.
   */
  @Test
  public void testInvalidMoveOnOccupiedCell() {
    Rules rules = new Rules();
    // Place a mark at position (0,0)
    rules.placeMark(0, 0, 1);
    
    assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after placing a mark");
  }

  /**
   * Tests that the game can be started and ended without issues.
   */
  @Test
  public void testGameLifecycle() {
    Game game = new Game();
    assertDoesNotThrow(() -> {
      game.startGame();
      game.endGame();
    });
  }

  /**
   * Tests that players can be created with correct IDs.
   */
  @Test
  public void testPlayerCreation() {
    Player player1 = new Player(1);
    Player player2 = new Player(2);
    
    assertEquals(1, player1.getPlayerId(), "Player 1 should have ID 1");
    assertEquals(2, player2.getPlayerId(), "Player 2 should have ID 2");
  }
}