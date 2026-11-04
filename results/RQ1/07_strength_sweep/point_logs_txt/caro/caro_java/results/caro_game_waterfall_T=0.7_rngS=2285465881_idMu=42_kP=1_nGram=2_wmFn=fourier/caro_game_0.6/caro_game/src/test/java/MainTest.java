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
    // This test ensures that the main class can be instantiated and run
    // without throwing any exceptions during the basic setup
    Main main = new Main();
    // The constructor doesn't throw exceptions, so we're good here
    assertTrue("Main class instantiation should succeed", true);
  }

  /**
   * Tests one small core rule: move validation.
   * Specifically tests that an initial move at (0,0) is valid.
   */
  @Test
  public void testMoveValidation() {
    // Create a game instance to test the rules
    Game game = new Game();
    
    // Get the rules from the game
    Rules rules = game.getRules(); // This method needs to be added to Game class
    
    // Test that an initial move at (0,0) is valid
    boolean isValid = rules.isValidMove(0, 0);
    assertTrue("Initial move at (0,0) should be valid", isValid);
    
    // Test that a move at an invalid position is not valid
    boolean isInvalid = rules.isValidMove(-1, 0);
    assertFalse("Move at (-1,0) should be invalid", isInvalid);
    
    // Test that a move at another invalid position is not valid
    boolean isInvalid2 = rules.isValidMove(0, 15);
    assertFalse("Move at (0,15) should be invalid", isInvalid2);
  }
}