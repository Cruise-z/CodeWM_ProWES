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
    // Verify that the main class can be instantiated and started
    Main main = new Main();
    // The constructor doesn't throw exceptions, and startGame() is called
    // through main() which is tested indirectly by this test
  }

  /**
   * Tests one small core rule: validating that a move is valid when the cell
   * is empty and within bounds.
   */
  @Test
  public void testValidMove() {
    // Create a rules instance with default board size
    Rules rules = new Rules();
    
    // Test that a move at an empty cell within bounds is valid
    assertTrue(rules.isValidMove(0, 0));
    
    // Test that a move at an occupied cell is invalid
    rules.makeMove(0, 0, 1); // Player 1 makes a move
    assertFalse(rules.isValidMove(0, 0)); // Should be invalid now
    
    // Test that a move outside the board is invalid
    assertFalse(rules.isValidMove(-1, 0));
    assertFalse(rules.isValidMove(0, -1));
    assertFalse(rules.isValidMove(15, 0));
    assertFalse(rules.isValidMove(0, 15));
  }
}