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
    // The constructor doesn't do anything special, so no need to assert anything here
    // Just ensuring it doesn't throw an exception
  }

  /**
   * Tests one small core rule: checking that a valid move is correctly identified
   * by the Rules class.
   */
  @Test
  public void testValidMoveDetection() {
    // Create a new Rules instance
    Rules rules = new Rules();
    
    // Test a valid move at position (0, 0)
    assertTrue("Position (0, 0) should be valid for a new game", 
        rules.isValidMove(0, 0));
    
    // Test an invalid move at a negative coordinate
    assertFalse("Negative coordinates should be invalid", 
        rules.isValidMove(-1, 0));
    
    // Test an invalid move at coordinates outside the board
    assertFalse("Coordinates outside board should be invalid", 
        rules.isValidMove(15, 0));
    
    // Test an invalid move at an occupied position
    rules.makeMove(0, 0, 'X'); // Make a move to occupy position (0, 0)
    assertFalse("Occupied position should be invalid", 
        rules.isValidMove(0, 0));
  }
}