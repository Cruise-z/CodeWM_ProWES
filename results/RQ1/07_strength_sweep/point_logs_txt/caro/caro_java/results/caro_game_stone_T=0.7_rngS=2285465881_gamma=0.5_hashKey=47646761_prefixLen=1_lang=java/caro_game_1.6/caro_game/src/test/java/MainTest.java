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
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring of the Caro game.
   * Ensures that the Main class can instantiate and start the Game correctly.
   */
  @Test
  public void testRuntimeWiring() {
    // Verify that we can create instances of the core classes
    assertDoesNotThrow(() -> new Main());
    assertDoesNotThrow(() -> new Game());
    assertDoesNotThrow(() -> new Player(1));
    assertDoesNotThrow(() -> new Rules());
  }

  /**
   * Tests a small core rule: move validation.
   * Verifies that the Rules class correctly identifies valid moves.
   */
  @Test
  public void testMoveValidation() {
    Rules rules = new Rules();
    
    // Test valid move in the center of the board
    assertTrue(rules.isValidMove(7, 7), "Center position should be valid");
    
    // Test invalid move outside board boundaries
    assertFalse(rules.isValidMove(-1, 5), "Negative row should be invalid");
    assertFalse(rules.isValidMove(15, 5), "Row beyond board size should be invalid");
    assertFalse(rules.isValidMove(5, -1), "Negative column should be invalid");
    assertFalse(rules.isValidMove(5, 15), "Column beyond board size should be invalid");
    
    // Test invalid move on occupied position
    rules.makeMove(7, 7, 1); // Make a move to occupy position
    assertFalse(rules.isValidMove(7, 7), "Occupied position should be invalid");
  }
}