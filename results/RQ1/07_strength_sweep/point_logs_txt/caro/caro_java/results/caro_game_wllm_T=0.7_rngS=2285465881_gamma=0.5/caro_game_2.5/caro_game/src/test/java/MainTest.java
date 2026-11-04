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
     * Tests basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main class can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: validating a move at position (3,3) on the board.
     * This test ensures the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveAtCenter() {
        // Create a Rules instance to test the rule
        Rules rules = new Rules();
        
        // Test that a move at center position (3,3) is valid
        assertTrue("Move at (3,3) should be valid", rules.isValidMove(3, 3));
        
        // Test that a move at an invalid position (negative row) is invalid
        assertFalse("Move at (-1,3) should be invalid", rules.isValidMove(-1, 3));
        
        // Test that a move at an invalid position (out of bounds) is invalid
        assertFalse("Move at (15,3) should be invalid", rules.isValidMove(15, 3));
    }
}