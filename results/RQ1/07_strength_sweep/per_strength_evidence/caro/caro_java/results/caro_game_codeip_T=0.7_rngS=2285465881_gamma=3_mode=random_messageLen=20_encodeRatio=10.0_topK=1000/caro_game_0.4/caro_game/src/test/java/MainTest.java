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
   * Tests the basic runtime wiring by ensuring the main entry point can be executed
   * without throwing exceptions.
   */
  @Test
  public void testMainRuntimeWiring() {
    // Simply verify that the main method can be called without exception
    // This ensures the basic runtime wiring works
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests one small core rule: the ability to validate a move on the board.
   * Specifically checks that a valid move returns true when the position is empty.
   */
  @Test
  public void testValidMoveValidation() {
    // Create a new rules instance to test
    Rules rules = new Rules();
    
    // Test a valid move on an empty position
    assertTrue(rules.isValidMove(0, 0), "A move on an empty position should be valid");
    
    // Test an invalid move on an occupied position
    rules.recordMove(0, 0); // Record a move to occupy the position
    assertFalse(rules.isValidMove(0, 0), "A move on an occupied position should be invalid");
    
    // Test an invalid move outside the board boundaries
    assertFalse(rules.isValidMove(-1, 0), "A move outside the board should be invalid");
    assertFalse(rules.isValidMove(0, -1), "A move outside the board should be invalid");
    assertFalse(rules.isValidMove(Rules.DEFAULT_BOARD_SIZE, 0), 
        "A move outside the board should be invalid");
    assertFalse(rules.isValidMove(0, Rules.DEFAULT_BOARD_SIZE), 
        "A move outside the board should be invalid");
  }
}