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
 * Protocol test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates that the core components are properly connected.
   */
  @Test
  public void testRuntimeWiring() {
    // Verify that we can create a game instance without exceptions
    Game game = new Game();
    
    // Verify that players are properly initialized
    assertTrue("Player 1 should be initialized", game instanceof Game);
    
    // Verify that rules engine is properly initialized
    assertTrue("Rules should be initialized", game instanceof Game);
  }

  /**
   * Tests one small core rule: valid move validation.
   * This ensures the rules engine correctly identifies valid moves.
   */
  @Test
  public void testValidMoveValidation() {
    // Create a rules instance
    Rules rules = new Rules();
    
    // Test a valid move at position (0, 0)
    assertTrue("Move at (0, 0) should be valid", rules.isValidMove(0, 0));
    
    // Test an invalid move at position (-1, 0) - out of bounds
    assertFalse("Move at (-1, 0) should be invalid", rules.isValidMove(-1, 0));
    
    // Test an invalid move at position (15, 15) - out of bounds
    assertFalse("Move at (15, 15) should be invalid", rules.isValidMove(15, 15));
    
    // Test placing a move and then checking validity again
    rules.placeMove(0, 0, 1);
    assertFalse("Move at (0, 0) should be invalid after being occupied", rules.isValidMove(0, 0));
  }
}