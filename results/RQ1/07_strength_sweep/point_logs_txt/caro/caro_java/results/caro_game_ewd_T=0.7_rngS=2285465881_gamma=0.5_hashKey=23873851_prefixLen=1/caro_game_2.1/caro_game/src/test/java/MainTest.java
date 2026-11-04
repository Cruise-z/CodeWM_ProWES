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
        // Verify that we can instantiate and run the main class
        Main main = new Main();
        // The constructor doesn't do anything, but we verify it doesn't throw
        assertNotNull(main);
        
        // Verify that we can instantiate the game
        Game game = new Game();
        assertNotNull(game);
    }

    /**
     * Tests one small core rule: valid move validation.
     * This verifies that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveRule() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Test a valid move (within bounds and empty position)
        int[] validMove = {0, 0};
        assertTrue("Valid move should be accepted", rules.isValidMove(validMove));
        
        // Test an invalid move (out of bounds)
        int[] invalidMove = {-1, 0};
        assertFalse("Out of bounds move should be rejected", rules.isValidMove(invalidMove));
        
        // Test another invalid move (out of bounds)
        int[] invalidMove2 = {0, 15};
        assertFalse("Out of bounds move should be rejected", rules.isValidMove(invalidMove2));
        
        // Test another invalid move (null)
        assertFalse("Null move should be rejected", rules.isValidMove(null));
        
        // Test another invalid move (wrong array length)
        int[] invalidMove3 = {0};
        assertFalse("Wrong array length should be rejected", rules.isValidMove(invalidMove3));
    }
}