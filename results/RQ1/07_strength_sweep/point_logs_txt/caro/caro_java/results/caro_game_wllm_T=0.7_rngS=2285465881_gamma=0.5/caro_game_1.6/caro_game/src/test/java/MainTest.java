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
   * Tests the basic runtime wiring by ensuring the main class can be instantiated
   * and the game can be started and ended without exceptions.
   */
  @Test
  public void testRuntimeWiring() {
    // Verify that Main can be instantiated and run without throwing exceptions
    Main main = new Main();
    assertNotNull(main);
    
    // Since startGame and endGame are void methods, we just verify they don't throw exceptions
    // when called on a properly initialized game
    main.game = new Game();
    assertNotNull(main.game);
    
    // These calls should not throw any exceptions
    main.game.startGame();
    main.game.endGame();
  }

  /**
   * Tests one small core rule: the validity of moves on the board.
   * This test ensures that the Rules class correctly identifies valid and invalid moves.
   */
  @Test
  public void testMoveValidation() {
    // Create a new Rules instance with a small board for easier testing
    Rules rules = new Rules(5, 3); // 5x5 board, need 3 in a row to win
    
    // Test valid moves (empty positions)
    assertTrue(rules.isValidMove(0, 0));
    assertTrue(rules.isValidMove(2, 3));
    assertTrue(rules.isValidMove(4, 4));
    
    // Place a stone at position (1,1) for player 1
    rules.placeStone(1, 1, 1);
    
    // Test invalid moves (occupied positions)
    assertFalse(rules.isValidMove(1, 1));
    
    // Test invalid moves (out of bounds)
    assertFalse(rules.isValidMove(-1, 0));
    assertFalse(rules.isValidMove(0, -1));
    assertFalse(rules.isValidMove(5, 0));
    assertFalse(rules.isValidMove(0, 5));
  }
}