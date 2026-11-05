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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without throwing exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and run without exception
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: the validity of a move in the game rules.
     * Specifically tests that an empty board position is valid.
     */
    @Test
    public void testMoveValidation() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) is valid on an empty board
        assertTrue(rules.isValidMove(0, 0), "Move at (0, 0) should be valid on an empty board");
        
        // Test that a move at position (1, 1) is valid on an empty board
        assertTrue(rules.isValidMove(1, 1), "Move at (1, 1) should be valid on an empty board");
        
        // Test that a move at position (2, 2) is valid on an empty board
        assertTrue(rules.isValidMove(2, 2), "Move at (2, 2) should be valid on an empty board");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1, 0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0, -1) should be invalid");
        assertFalse(rules.isValidMove(3, 0), "Move at (3, 0) should be invalid");
        assertFalse(rules.isValidMove(0, 3), "Move at (0, 3) should be invalid");
    }
}