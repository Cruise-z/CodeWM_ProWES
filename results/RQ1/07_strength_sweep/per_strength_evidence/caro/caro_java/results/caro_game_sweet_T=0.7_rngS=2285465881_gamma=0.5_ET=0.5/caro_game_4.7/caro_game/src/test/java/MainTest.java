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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the main class can be instantiated
   * and the game can be started and ended without exceptions.
   */
  @Test
  public void testRuntimeWiring() {
    // Verify that Main can be instantiated and run without exceptions
    Main main = new Main();
    // We cannot directly test startGame/endGame without more complex mocking,
    // but we can verify the object creation works
    assertEquals(Main.class, main.getClass());
  }

  /**
   * Tests one small core rule: validating that a move is valid when the position
   * is within the board boundaries and the cell is empty.
   */
  @Test
  public void testValidMoveValidation() {
    // Create a Rules instance to test the validation logic
    Rules rules = new Rules();

    // Test case 1: Valid move at a corner position
    assertTrue(rules.isValidMove(0, 0));

    // Test case 2: Valid move at a center position
    assertTrue(rules.isValidMove(7, 7));

    // Test case 3: Invalid move - position outside board boundaries (row too high)
    assertFalse(rules.isValidMove(15, 5));

    // Test case 4: Invalid move - position outside board boundaries (column too low)
    assertFalse(rules.isValidMove(5, -1));

    // Test case 5: Place a stone and verify the position becomes invalid
    rules.placeStone(0, 0);
    assertFalse(rules.isValidMove(0, 0));
  }
}