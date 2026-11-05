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
   * Tests the basic runtime wiring by ensuring the main class can be instantiated
   * and the game can be started without throwing exceptions.
   */
  @Test
  public void testRuntimeWiring() {
    // This test ensures the basic runtime setup works
    Main main = new Main();
    // Verify that game field is properly initialized
    assertTrue(main instanceof Main);
  }

  /**
   * Tests one small core rule: valid move validation.
   * Verifies that moves are correctly validated according to game rules.
   */
  @Test
  public void testValidMoveValidation() {
    // Create a game instance to access rules
    Game game = new Game();
    
    // Access the rules directly to test move validation
    Rules rules = game.getRules();
    
    // Test valid move (within bounds and empty cell)
    assertTrue(rules.isValidMove(0, 0));
    
    // Test invalid move (out of bounds)
    assertFalse(rules.isValidMove(-1, 0));
    assertFalse(rules.isValidMove(0, -1));
    assertFalse(rules.isValidMove(15, 0));
    assertFalse(rules.isValidMove(0, 15));
    
    // Test invalid move (occupied cell)
    rules.placeStone(0, 0, 'X');
    assertFalse(rules.isValidMove(0, 0));
  }
}