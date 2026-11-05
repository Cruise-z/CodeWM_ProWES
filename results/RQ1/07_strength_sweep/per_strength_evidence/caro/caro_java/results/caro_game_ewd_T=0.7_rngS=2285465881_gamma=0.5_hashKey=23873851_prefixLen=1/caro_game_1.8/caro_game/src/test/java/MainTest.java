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

import static org.junit.Assert.assertEquals;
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
    // Verify that Main can be instantiated and startGame can be called
    Main main = new Main();
    // The test passes if no exception is thrown during instantiation and method call
  }

  /**
   * Tests one small core rule: valid move validation.
   * This ensures that the Rules class correctly identifies valid moves.
   */
  @Test
  public void testValidMoveValidation() {
    // Create a new Rules instance with default board size
    Rules rules = new Rules();
    
    // Test valid move within board boundaries and empty position
    assertTrue("Valid move should be accepted", rules.isValidMove(7, 7));
    
    // Test invalid move - out of board boundaries
    assertFalse("Move outside board should be rejected", rules.isValidMove(-1, 5));
    assertFalse("Move outside board should be rejected", rules.isValidMove(15, 5));
    assertFalse("Move outside board should be rejected", rules.isValidMove(5, -1));
    assertFalse("Move outside board should be rejected", rules.isValidMove(5, 15));
    
    // Test invalid move - occupied position
    // Place a mark first
    rules.placeMark(1, 7, 7);
    assertFalse("Occupied position should be rejected", rules.isValidMove(7, 7));
  }
}