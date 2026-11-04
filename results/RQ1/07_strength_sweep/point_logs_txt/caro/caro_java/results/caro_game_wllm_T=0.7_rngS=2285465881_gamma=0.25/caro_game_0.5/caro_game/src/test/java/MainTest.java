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
   * Tests the basic runtime wiring by ensuring the main entry point can be called
   * without exceptions and that the game lifecycle methods are properly invoked.
   */
  @Test
  public void testRuntimeWiring() {
    // This test ensures that the Main class can be instantiated and its main method
    // can be called without throwing exceptions. It doesn't test the actual game logic
    // but verifies that the runtime components are wired together correctly.
    
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    }, "Main class should be able to run without exceptions");
  }

  /**
   * Tests a small core rule: the validity of moves on the game board.
   * Specifically checks that moves within bounds and on empty cells are valid.
   */
  @Test
  public void testValidMoveRule() {
    // Create a Rules instance to test the move validation logic
    Rules rules = new Rules();
    
    // Test a valid move at position (0, 0) which should be valid
    assertTrue(rules.isValidMove(0, 0), 
        "Move at (0, 0) should be valid as it's within bounds and the cell is empty");
    
    // Test placing the move to make sure it works
    assertTrue(rules.placeMove(0, 0), 
        "Placing a move at (0, 0) should succeed");
    
    // Test that the same move is no longer valid after being placed
    assertFalse(rules.isValidMove(0, 0), 
        "Move at (0, 0) should no longer be valid after being placed");
    
    // Test invalid moves outside the board boundaries
    assertFalse(rules.isValidMove(-1, 0), 
        "Move at (-1, 0) should be invalid due to negative row index");
    
    assertFalse(rules.isValidMove(0, -1), 
        "Move at (0, -1) should be invalid due to negative column index");
    
    assertFalse(rules.isValidMove(15, 0), 
        "Move at (15, 0) should be invalid due to exceeding board size");
    
    assertFalse(rules.isValidMove(0, 15), 
        "Move at (0, 15) should be invalid due to exceeding board size");
  }
}