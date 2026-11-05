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
     * Tests one small core rule: the validity of moves on the game board.
     * Specifically tests that moves within bounds and on empty positions are valid.
     */
    @Test
    public void testMoveValidation() {
        // Create a new Rules instance to test
        Rules rules = new Rules();
        
        // Test a valid move (within bounds and on empty position)
        assertTrue(rules.isValidMove(7, 7), "Valid move at center should be accepted");
        
        // Make a move to occupy that position
        rules.recordMove(7, 7, 1);
        
        // Test that the same position is now invalid (occupied)
        assertFalse(rules.isValidMove(7, 7), "Occupied position should not be valid");
        
        // Test invalid moves (out of bounds)
        assertFalse(rules.isValidMove(-1, 7), "Negative row should be invalid");
        assertFalse(rules.isValidMove(7, -1), "Negative column should be invalid");
        assertFalse(rules.isValidMove(15, 7), "Row beyond board size should be invalid");
        assertFalse(rules.isValidMove(7, 15), "Column beyond board size should be invalid");
    }
}