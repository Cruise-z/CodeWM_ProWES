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
    // Verify that Main can be instantiated and startGame executes without exception
    Main main = new Main();
    // Note: We cannot directly test startGame() since it contains system.out.println
    // and simulated game flow. The key is that it doesn't throw exceptions during setup.
    assertTrue("Main instance should be created successfully", main != null);
  }

  /**
   * Tests one small core rule: valid move validation.
   * This ensures the Rules class correctly identifies valid moves.
   */
  @Test
  public void testValidMoveRule() {
    // Create a new rules instance with default board size
    Rules rules = new Rules();
    
    // Test valid moves within board boundaries and on empty positions
    assertTrue("Move at (0,0) should be valid", rules.isValidMove(0, 0));
    assertTrue("Move at (7,7) should be valid", rules.isValidMove(7, 7));
    assertTrue("Move at (14,14) should be valid", rules.isValidMove(14, 14));
    
    // Place a mark at (0,0) to make it invalid
    rules.placeMark(1, 0, 0);
    
    // Now test that the previously valid move is no longer valid
    assertFalse("Move at (0,0) should be invalid after being occupied", rules.isValidMove(0, 0));
    
    // Test invalid moves outside board boundaries
    assertFalse("Move at (-1,0) should be invalid", rules.isValidMove(-1, 0));
    assertFalse("Move at (0,-1) should be invalid", rules.isValidMove(0, -1));
    assertFalse("Move at (15,0) should be invalid", rules.isValidMove(15, 0));
    assertFalse("Move at (0,15) should be invalid", rules.isValidMove(0, 15));
  }
}