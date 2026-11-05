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

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the Main class can be instantiated
   * and the game can be started and ended without exceptions.
   */
  @org.junit.jupiter.api.Test
  public void testRuntimeWiring() {
    // Ensure Main class can be instantiated and run without throwing exceptions
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We cannot directly test startGame/endGame without more complex setup,
      // but we can verify the object creation works
      assertNotNull(main);
    });
  }

  /**
   * Tests one small core rule: valid move validation in the Rules class.
   * Specifically tests that a move within board boundaries and on an empty spot is valid.
   */
  @org.junit.jupiter.api.Test
  public void testValidMoveRule() {
    // Create a new Rules instance
    Rules rules = new Rules();

    // Test a valid move - within boundaries and on an empty spot
    assertTrue(rules.isValidMove(7, 7), "A move at the center of the board should be valid");

    // Test an invalid move - outside board boundaries
    assertFalse(rules.isValidMove(-1, 5), "A move with negative row should be invalid");
    assertFalse(rules.isValidMove(15, 5), "A move beyond board size should be invalid");
    assertFalse(rules.isValidMove(5, -1), "A move with negative column should be invalid");
    assertFalse(rules.isValidMove(5, 15), "A move beyond board size column should be invalid");

    // Test placing a stone and then validating the same position
    rules.placeStone(7, 7, 1); // Place a stone for player 1
    assertFalse(rules.isValidMove(7, 7), "A move on an occupied spot should be invalid");
  }
}