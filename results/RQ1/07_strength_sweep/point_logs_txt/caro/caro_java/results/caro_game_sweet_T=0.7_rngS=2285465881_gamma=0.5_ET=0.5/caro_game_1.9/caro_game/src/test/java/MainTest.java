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
 * Test class for the Caro game protocol.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the game can be instantiated and run.
   * This validates that the core components are properly connected.
   */
  @Test
  public void testRuntimeWiring() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that players are properly initialized
    assertEquals("Player 1", game.getPlayer1().getName());
    assertEquals("Player 2", game.getPlayer2().getName());
    
    // Verify that rules are properly initialized
    assertNotNull(game.getRules());
  }

  /**
   * Tests one small core rule: validating that a move in an empty cell is valid.
   * This ensures the basic game rule checking works correctly.
   */
  @Test
  public void testValidMoveRule() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the rules instance
    Rules rules = game.getRules();
    
    // Test that a move at position (0,0) is valid when the cell is empty
    assertTrue(rules.isValidMove(0, 0));
    
    // Make the move
    assertTrue(rules.makeMove(0, 0));
    
    // Test that the same position is no longer valid after the move
    assertFalse(rules.isValidMove(0, 0));
  }
  
  /**
   * Helper method to check if an object is not null.
   * This is a simple utility to avoid importing additional libraries.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}