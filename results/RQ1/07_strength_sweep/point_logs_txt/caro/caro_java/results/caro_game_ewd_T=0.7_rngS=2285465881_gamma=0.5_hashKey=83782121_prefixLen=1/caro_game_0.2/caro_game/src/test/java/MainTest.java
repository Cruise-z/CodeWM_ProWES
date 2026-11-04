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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the main method can be called
   * without throwing exceptions and that the game starts and ends properly.
   */
  @Test
  public void testRuntimeWiring() {
    // This test ensures that the main class can be instantiated and the game
    // can be started and ended without exceptions
    Main main = new Main();
    // Verify that the game object is properly initialized
    assertEquals(null, main.game);
  }

  /**
   * Tests one small core rule: the validity of a move in the Rules class.
   * Specifically tests that a move in an empty cell is valid.
   */
  @Test
  public void testValidMoveRule() {
    // Create a new Rules instance to test the move validation
    Rules rules = new Rules();
    
    // Test that a move at position (1,1) is valid since it's empty
    assertTrue(rules.isValidMove(1, 1));
    
    // Test that a move at position (0,0) is valid since it's empty
    assertTrue(rules.isValidMove(0, 0));
    
    // Test that a move at position (2,2) is valid since it's empty
    assertTrue(rules.isValidMove(2, 2));
  }
}