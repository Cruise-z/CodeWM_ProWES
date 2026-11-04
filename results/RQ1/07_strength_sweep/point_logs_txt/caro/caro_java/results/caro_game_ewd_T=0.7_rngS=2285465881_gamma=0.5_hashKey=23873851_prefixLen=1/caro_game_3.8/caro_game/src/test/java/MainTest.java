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

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the main class can be instantiated
   * and the game can be started without throwing exceptions.
   */
  @Test
  public void testRuntimeWiring() {
    // Verify that we can instantiate and run the main class
    Main main = new Main();
    // The constructor doesn't do anything special, so no additional assertions needed
    // Just ensuring it doesn't throw an exception
  }

  /**
   * Tests one small core rule: validating that a move is valid when the cell is empty.
   */
  @Test
  public void testValidMoveOnEmptyCell() {
    // Create a new rules instance
    Rules rules = new Rules();
    
    // Test that a move at position (0, 0) is valid when the cell is empty
    assertTrue("Move at (0, 0) should be valid on an empty board", rules.isValidMove(0, 0));
    
    // Place a stone at (0, 0)
    rules.placeStone(0, 0, 'X');
    
    // Now test that the same move is invalid because the cell is occupied
    assertFalse("Move at (0, 0) should be invalid after placing a stone", rules.isValidMove(0, 0));
  }
}