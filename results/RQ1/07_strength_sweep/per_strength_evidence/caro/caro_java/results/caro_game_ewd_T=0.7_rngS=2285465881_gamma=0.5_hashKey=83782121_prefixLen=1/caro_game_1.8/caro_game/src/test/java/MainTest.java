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

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main application can be instantiated and run without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainApplicationStartup() {
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    }, "Main application should start without exceptions");
  }

  /**
   * Tests the basic game rule validation for a valid move.
   * This verifies one small core rule.
   */
  @Test
  public void testValidMoveValidation() {
    Rules rules = new Rules();
    assertTrue(rules.isValidMove(0, 0, 'X'), 
        "A move at (0,0) with symbol 'X' should be valid");
    assertTrue(rules.isValidMove(1, 2, 'O'), 
        "A move at (1,2) with symbol 'O' should be valid");
  }

  /**
   * Tests the basic game rule validation for an invalid move due to out of bounds.
   * This verifies one small core rule.
   */
  @Test
  public void testInvalidMoveOutOfBounds() {
    Rules rules = new Rules();
    assertFalse(rules.isValidMove(-1, 0, 'X'), 
        "A move at (-1,0) should be invalid due to out of bounds");
    assertFalse(rules.isValidMove(0, 3, 'O'), 
        "A move at (0,3) should be invalid due to out of bounds");
  }

  /**
   * Tests the basic game rule validation for an invalid move due to occupied space.
   * This verifies one small core rule.
   */
  @Test
  public void testInvalidMoveOccupiedSpace() {
    Rules rules = new Rules();
    // Make a move first to occupy a space
    rules.makeMove(0, 0, 'X');
    assertFalse(rules.isValidMove(0, 0, 'O'), 
        "A move at (0,0) should be invalid when already occupied");
  }

  /**
   * Tests the basic game rule validation for an invalid move due to invalid symbol.
   * This verifies one small core rule.
   */
  @Test
  public void testInvalidMoveInvalidSymbol() {
    Rules rules = new Rules();
    assertFalse(rules.isValidMove(0, 0, 'Z'), 
        "A move with symbol 'Z' should be invalid");
    assertFalse(rules.isValidMove(1, 1, '1'), 
        "A move with symbol '1' should be invalid");
  }
}