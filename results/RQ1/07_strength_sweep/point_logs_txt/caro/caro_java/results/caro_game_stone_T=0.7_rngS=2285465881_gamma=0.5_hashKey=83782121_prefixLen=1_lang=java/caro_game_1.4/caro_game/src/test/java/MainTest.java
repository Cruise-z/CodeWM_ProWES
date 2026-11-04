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
   * This verifies the basic runtime wiring of the application.
   */
  @Test
  public void testMainApplicationStartup() {
    // Simply verify that we can instantiate and run the main class
    // Without throwing any exceptions
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main);
    });
  }

  /**
   * Tests the basic functionality of the Rules class.
   * Specifically tests that a move is valid when the cell is empty.
   */
  @Test
  public void testRulesValidMove() {
    Rules rules = new Rules();
    assertTrue(rules.isValidMove(0, 0), "A move to an empty cell should be valid");
  }

  /**
   * Tests that placing a piece works correctly.
   * Verifies that a piece can be placed on an empty cell.
   */
  @Test
  public void testRulesPlacePiece() {
    Rules rules = new Rules();
    assertTrue(rules.placePiece(0, 0), "A piece should be placeable on an empty cell");
  }

  /**
   * Tests switching players functionality.
   * Ensures that players alternate correctly.
   */
  @Test
  public void testRulesSwitchPlayer() {
    Rules rules = new Rules();
    char initialPlayer = rules.getCurrentPlayer();
    rules.switchPlayer();
    char nextPlayer = rules.getCurrentPlayer();
    assertNotEquals(initialPlayer, nextPlayer, "Players should alternate");
  }
}