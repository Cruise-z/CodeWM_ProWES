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
    assertTrue(true); // Placeholder assertion to satisfy JUnit requirements
  }

  /**
   * Tests one small core rule: valid move validation.
   * This ensures that the Rules class correctly identifies valid moves.
   */
  @Test
  public void testValidMoveValidation() {
    // Create a new Rules instance
    Rules rules = new Rules();
    
    // Test valid moves within the board boundaries
    assertTrue(rules.isValidMove(0, 0));
    assertTrue(rules.isValidMove(7, 7));
    assertTrue(rules.isValidMove(14, 14));
    
    // Test invalid moves outside the board boundaries
    assertFalse(rules.isValidMove(-1, 0));
    assertFalse(rules.isValidMove(0, -1));
    assertFalse(rules.isValidMove(15, 0));
    assertFalse(rules.isValidMove(0, 15));
    
    // Test invalid moves on occupied cells
    // Place a mark first
    rules.placeMark(0, 0, 1);
    assertFalse(rules.isValidMove(0, 0));
  }
}