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
 * This test ensures basic runtime wiring and validates one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the main class can be instantiated
   * and the game can be started and ended without throwing exceptions.
   */
  @Test
  public void testRuntimeWiring() {
    // Verify that we can instantiate the main class
    Main main = new Main();
    assertNotNull(main);
    
    // Verify that we can start and end the game without exception
    assertDoesNotThrow(() -> {
      main.game = new Game();
      main.game.startGame();
      main.game.endGame();
    });
  }

  /**
   * Tests one small core rule: the validity of a move on the board.
   * Specifically, tests that an invalid move (outside board boundaries) is rejected.
   */
  @Test
  public void testMoveValidation() {
    // Create a new Rules instance to test move validation
    Rules rules = new Rules();
    
    // Test an invalid move outside board boundaries
    assertFalse(rules.isValidMove(-1, 0), "Move at (-1, 0) should be invalid");
    assertFalse(rules.isValidMove(0, -1), "Move at (0, -1) should be invalid");
    assertFalse(rules.isValidMove(19, 0), "Move at (19, 0) should be invalid");
    assertFalse(rules.isValidMove(0, 19), "Move at (0, 19) should be invalid");
    
    // Test a valid initial move
    assertTrue(rules.isValidMove(9, 9), "Move at (9, 9) should be valid initially");
    
    // Test that an occupied position is invalid
    // Make a move at (9, 9)
    Player player = new Player("TestPlayer");
    player.makeMove(9, 9);
    // Now try to make another move at the same position
    assertFalse(rules.isValidMove(9, 9), "Move at (9, 9) should be invalid after being taken");
  }
}