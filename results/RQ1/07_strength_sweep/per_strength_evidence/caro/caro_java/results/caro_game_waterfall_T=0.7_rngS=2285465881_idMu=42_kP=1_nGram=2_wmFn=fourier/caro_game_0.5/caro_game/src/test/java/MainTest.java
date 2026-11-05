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

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that we can instantiate and run the main class
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that the game can be started (this should not throw exceptions)
        // Note: We don't actually run the full game loop here since that would 
        // require more complex mocking and is outside the scope of this minimal test
        assertNotNull(main.game);
    }

    /**
     * Tests one small core rule: the validity of a move in the center of the board.
     * This ensures the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveInCenter() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test a move in the center of the board (which should be valid initially)
        boolean isValid = rules.isValidMove(7, 7);
        
        // Assert that the move is valid (since the center position should be empty)
        assertTrue("Move at center (7,7) should be valid", isValid);
    }

    /**
     * Tests one small core rule: the validity of a move outside the board boundaries.
     * This ensures the Rules class correctly rejects invalid coordinates.
     */
    @Test
    public void testInvalidMoveOutsideBoard() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test a move outside the board boundaries (should be invalid)
        boolean isValid = rules.isValidMove(-1, 5);
        
        // Assert that the move is invalid
        assertFalse("Move at (-1,5) should be invalid", isValid);
    }
}