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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main application can be instantiated and run without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainApplicationStartup() {
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    }, "Main application should start without exceptions");
  }

  /**
   * Tests the basic game orchestration functionality.
   * Verifies that Game can be instantiated and its methods can be called.
   */
  @Test
  public void testGameOrchestration() {
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");

    // Test startGame method
    assertDoesNotThrow(() -> game.startGame(), "startGame should not throw exception");

    // Test endGame method
    assertDoesNotThrow(() -> game.endGame(), "endGame should not throw exception");
  }

  /**
   * Tests the core rule validation for a valid move.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testValidMoveRule() {
    Rules rules = new Rules();
    assertTrue(rules.isValidMove(7, 7), "Middle position should be valid initially");
    assertFalse(rules.isValidMove(-1, 5), "Negative row coordinate should be invalid");
    assertFalse(rules.isValidMove(5, 15), "Column exceeding board size should be invalid");
  }

  /**
   * Tests the win condition checking functionality.
   * Verifies that a win condition can be properly detected.
   */
  @Test
  public void testWinCondition() {
    Rules rules = new Rules();
    
    // Place pieces to form a winning line
    rules.placePiece(0, 0);
    rules.placePiece(0, 1);
    rules.placePiece(0, 2);
    rules.placePiece(0, 3);
    rules.placePiece(0, 4);
    
    assertTrue(rules.checkWinCondition(0, 4), "Five consecutive pieces in a row should constitute a win");
  }
}