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
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Ensure that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * Specifically tests that moves within the board boundaries and on empty cells are valid.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance to test the move validation
        Rules rules = new Rules();
        
        // Test a valid move on an empty cell within board boundaries
        assertTrue(rules.isValidMove(7, 7), "A move at the center of the board should be valid");
        
        // Test another valid move
        assertTrue(rules.isValidMove(0, 0), "A move at the top-left corner should be valid");
        
        // Test a move outside the board boundaries (should be invalid)
        assertFalse(rules.isValidMove(-1, 5), "A move with negative row index should be invalid");
        assertFalse(rules.isValidMove(15, 5), "A move with row index exceeding board size should be invalid");
        assertFalse(rules.isValidMove(5, -1), "A move with negative column index should be invalid");
        assertFalse(rules.isValidMove(5, 15), "A move with column index exceeding board size should be invalid");
    }
}