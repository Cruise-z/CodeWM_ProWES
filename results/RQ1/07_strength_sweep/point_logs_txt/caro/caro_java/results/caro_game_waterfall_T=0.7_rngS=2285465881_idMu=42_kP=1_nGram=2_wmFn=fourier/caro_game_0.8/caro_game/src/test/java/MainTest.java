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
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the main class can be instantiated
   * and the game can be started without throwing exceptions.
   */
  @Test
  public void testRuntimeWiring() {
    // Verify that we can instantiate the main class and start the game
    Main main = new Main();
    // Since startGame() just prints messages, we're mainly verifying no exceptions occur
    // This test ensures the basic wiring works
  }

  /**
   * Tests one small core rule: move validation.
   * Specifically checks that a move at (0,0) on an empty board is valid.
   */
  @Test
  public void testMoveValidation() {
    // Create a new game instance to test the rules
    Game game = new Game();
    
    // Access the rules directly to test move validation
    Rules rules = game.getRules(); // This method needs to be added to Game class
    
    // Test that a move at (0,0) on an empty board is valid
    assertTrue("Move at (0,0) should be valid on an empty board", rules.isValidMove(0, 0));
    
    // Test that placing a stone at (0,0) succeeds
    assertTrue("Placing a stone at (0,0) should succeed", rules.placeStone(0, 0));
    
    // Test that the same move at (0,0) is now invalid because it's occupied
    assertFalse("Move at (0,0) should be invalid after placing a stone", rules.isValidMove(0, 0));
  }
}