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
   * Tests that the main entry point can be invoked without exception.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainEntryCanBeInvoked() {
    // This test mainly ensures that the Main class can be instantiated and executed
    // without throwing exceptions at the runtime level
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests that the game rules validation works correctly for a valid move.
   * This verifies one small core rule.
   */
  @Test
  public void testValidMoveValidation() {
    Rules rules = new Rules();
    
    // Test a valid move at position (0, 0)
    int[] validMove = {0, 0};
    assertTrue(rules.isValidMove(validMove), "A move at position (0,0) should be valid");
    
    // Test that the move is actually placed on the board
    assertTrue(rules.makeMove(validMove, 1), "The valid move should be successfully placed");
    
    // Test that the same position is now invalid after being occupied
    assertFalse(rules.isValidMove(validMove), "An occupied position should be invalid");
  }

  /**
   * Tests that the game rules validation correctly identifies invalid moves.
   * This verifies one small core rule.
   */
  @Test
  public void testInvalidMoveValidation() {
    Rules rules = new Rules();
    
    // Test null move
    assertFalse(rules.isValidMove(null), "Null move should be invalid");
    
    // Test move with wrong number of elements
    int[] invalidMove = {0}; // Only one element
    assertFalse(rules.isValidMove(invalidMove), "Move with wrong number of elements should be invalid");
    
    // Test move with negative coordinates
    int[] negativeMove = {-1, 0};
    assertFalse(rules.isValidMove(negativeMove), "Move with negative coordinates should be invalid");
    
    // Test move outside board boundaries
    int[] outOfBoundsMove = {15, 15};
    assertFalse(rules.isValidMove(outOfBoundsMove), "Move outside board boundaries should be invalid");
  }
}