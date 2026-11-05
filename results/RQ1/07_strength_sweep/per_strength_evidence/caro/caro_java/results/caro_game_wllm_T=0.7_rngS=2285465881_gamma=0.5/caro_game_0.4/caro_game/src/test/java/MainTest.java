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
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the main entry point can be called
   * without exceptions and that the game starts and ends correctly.
   */
  @Test
  public void testRuntimeWiring() {
    // Test that the main method can be invoked without throwing exceptions
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests one small core rule: the ability to validate moves on the game board.
   * This ensures the Rules class properly validates whether a move is allowed.
   */
  @Test
  public void testMoveValidation() {
    // Create a new Rules instance to test move validation
    Rules rules = new Rules();
    
    // Test valid move within board boundaries
    assertTrue(rules.isValidMove(7, 7), "Valid move at center of board should be accepted");
    
    // Test invalid move outside board boundaries
    assertFalse(rules.isValidMove(-1, 5), "Move outside board should be rejected");
    assertFalse(rules.isValidMove(15, 5), "Move outside board should be rejected");
    assertFalse(rules.isValidMove(5, -1), "Move outside board should be rejected");
    assertFalse(rules.isValidMove(5, 15), "Move outside board should be rejected");
    
    // Test invalid move on occupied cell
    rules.placePiece(7, 7); // Place a piece at center
    assertFalse(rules.isValidMove(7, 7), "Move on occupied cell should be rejected");
  }
}