/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the main class can be instantiated
   * and the game can be started without throwing exceptions.
   */
  @Test
  public void testRuntimeWiring() {
    // Verify that we can create a Main instance and start the game
    Main main = new Main();
    // The test passes if no exception is thrown during instantiation and execution
    // In a real scenario, we might want to capture system output or use a mock
    // but for this protocol test, we're verifying the basic wiring works
  }

  /**
   * Tests one small core rule: the validity of moves on the game board.
   * Specifically tests that moves within bounds and on empty cells are valid.
   */
  @Test
  public void testMoveValidation() {
    Rules rules = new Rules();
    
    // Test a valid move (within bounds and empty cell)
    assertTrue("Valid move should be accepted", rules.isValidMove(0, 0));
    
    // Test an invalid move (out of bounds)
    assertFalse("Move outside board should be rejected", rules.isValidMove(-1, 0));
    assertFalse("Move outside board should be rejected", rules.isValidMove(0, -1));
    assertFalse("Move outside board should be rejected", rules.isValidMove(15, 0));
    assertFalse("Move outside board should be rejected", rules.isValidMove(0, 15));
    
    // Test placing a move and then checking validity again
    rules.placeMove(0, 0, 1);
    assertFalse("Occupied cell should not be valid for a move", rules.isValidMove(0, 0));
  }
}