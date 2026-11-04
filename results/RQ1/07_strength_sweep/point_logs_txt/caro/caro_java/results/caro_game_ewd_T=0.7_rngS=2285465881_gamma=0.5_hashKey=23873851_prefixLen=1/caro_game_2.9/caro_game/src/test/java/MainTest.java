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

package com.caro.game;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main game can be instantiated and started without errors.
   */
  @Test
  public void testGameStartsSuccessfully() {
    // This test ensures the basic runtime wiring works
    Main main = new Main();
    // The constructor doesn't do anything special, but we verify no exceptions are thrown
    // during instantiation
    assertTrue("Main object should be instantiated successfully", main != null);
  }

  /**
   * Tests that the basic game rules validation works correctly.
   * Specifically tests the isValidMove method in Rules class.
   */
  @Test
  public void testBasicRulesValidation() {
    // Create a game instance to access the rules
    Game game = new Game();
    
    // Access the rules directly to test core functionality
    Rules rules = game.getRulesForTesting(); // This method needs to be added to Game class
    
    // Test valid move in bounds
    assertTrue("Valid move should be accepted", rules.isValidMove(0, 0));
    
    // Test invalid move out of bounds
    assertFalse("Invalid move (negative row) should be rejected", rules.isValidMove(-1, 0));
    assertFalse("Invalid move (negative column) should be rejected", rules.isValidMove(0, -1));
    assertFalse("Invalid move (exceeding row boundary) should be rejected", rules.isValidMove(15, 0));
    assertFalse("Invalid move (exceeding column boundary) should be rejected", rules.isValidMove(0, 15));
    
    // Test move on occupied cell
    rules.placeStone(0, 0, 'X');
    assertFalse("Occupied cell should not be valid for a move", rules.isValidMove(0, 0));
  }
}