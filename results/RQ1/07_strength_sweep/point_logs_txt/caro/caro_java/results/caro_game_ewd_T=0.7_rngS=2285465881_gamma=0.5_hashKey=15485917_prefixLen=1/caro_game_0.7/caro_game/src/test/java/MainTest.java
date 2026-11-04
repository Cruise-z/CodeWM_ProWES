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
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring of the application.
   * Ensures that the Main class can be instantiated and that the game
   * can be started without throwing exceptions.
   */
  @Test
  public void testRuntimeWiring() {
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main);
    });
  }

  /**
   * Tests one small core rule: the validity of a move on the game board.
   * This test ensures that the Rules class correctly identifies valid moves
   * at the beginning of the game when all cells are empty.
   */
  @Test
  public void testValidMoveAtStart() {
    Rules rules = new Rules();
    
    // Test that a move at position (0,0) is valid at the start of the game
    assertTrue(rules.isValidMove(0, 0));
    
    // Test that a move at position (7,7) is valid at the start of the game
    assertTrue(rules.isValidMove(7, 7));
    
    // Test that a move at position (14,14) is valid at the start of the game
    assertTrue(rules.isValidMove(14, 14));
    
    // Test that a move outside the board boundaries is invalid
    assertFalse(rules.isValidMove(-1, 0));
    assertFalse(rules.isValidMove(0, -1));
    assertFalse(rules.isValidMove(15, 0));
    assertFalse(rules.isValidMove(0, 15));
  }
}