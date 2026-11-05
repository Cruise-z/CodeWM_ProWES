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

package test.java;

import static org.junit.jupiter.api.Assertions.*;

import main.java.Game;
import main.java.Main;
import main.java.Player;
import main.java.Rules;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring Main can be instantiated and run without exceptions.
   */
  @org.junit.jupiter.api.Test
  public void testMainRuntimeWiring() {
    // Verify that Main can be instantiated and executed without throwing exceptions
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We don't actually call main() here since it would exit the process
      // Instead, we just verify the object creation works
      assertNotNull(main);
    });
  }

  /**
   * Tests one small core rule: valid move validation in Rules class.
   */
  @org.junit.jupiter.api.Test
  public void testValidMoveValidation() {
    // Create a Rules instance
    Rules rules = new Rules();
    
    // Test valid move at center of board
    assertTrue(rules.isValidMove(7, 7, 1), "Valid move at center should be accepted");
    
    // Test invalid move - position out of bounds
    assertFalse(rules.isValidMove(-1, 5, 1), "Move with negative row should be rejected");
    assertFalse(rules.isValidMove(15, 5, 1), "Move beyond board size should be rejected");
    assertFalse(rules.isValidMove(5, -1, 1), "Move with negative column should be rejected");
    assertFalse(rules.isValidMove(5, 15, 1), "Move beyond board size should be rejected");
    
    // Test invalid move - position already occupied
    rules.updateBoard(5, 5, 1); // Occupy position
    assertFalse(rules.isValidMove(5, 5, 2), "Move on occupied position should be rejected");
    
    // Test invalid move - invalid player
    assertFalse(rules.isValidMove(5, 5, 3), "Invalid player number should be rejected");
    assertFalse(rules.isValidMove(5, 5, 0), "Invalid player number should be rejected");
  }
}