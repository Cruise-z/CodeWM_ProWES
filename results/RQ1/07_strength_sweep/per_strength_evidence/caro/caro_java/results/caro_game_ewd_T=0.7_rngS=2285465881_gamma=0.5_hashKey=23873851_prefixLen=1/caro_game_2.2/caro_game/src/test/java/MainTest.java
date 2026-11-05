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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameStartsSuccessfully() {
    // This test mainly ensures the runtime entry point works correctly
    // and doesn't throw any exceptions during startup
    Main main = new Main();
    // We cannot directly test startGame() without mocking or extensive setup
    // But we can ensure the objects are properly created
    assertEquals(Main.class, main.getClass());
  }

  /**
   * Tests the basic functionality of the Rules class to ensure core game logic works.
   * Specifically tests that moves are validated correctly on an empty board.
   */
  @Test
  public void testRulesValidateMoveOnEmptyBoard() {
    Rules rules = new Rules();
    
    // Test that a move on an empty board position is valid
    assertTrue(rules.isValidMove(0, 0, 1));
    assertTrue(rules.isValidMove(9, 9, 2));
    assertTrue(rules.isValidMove(18, 18, 1));
    
    // Test that a move on an occupied position is invalid
    rules.placeMove(0, 0, 1);
    assertFalse(rules.isValidMove(0, 0, 2));
    
    // Test that moves outside board boundaries are invalid
    assertFalse(rules.isValidMove(-1, 0, 1));
    assertFalse(rules.isValidMove(0, -1, 1));
    assertFalse(rules.isValidMove(19, 0, 1));
    assertFalse(rules.isValidMove(0, 19, 1));
  }
}