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
 * Test class for the Caro game protocol.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main entry point
     * can be executed without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // This test ensures that the Main class can be instantiated
        // and its main method can be called without throwing exceptions.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: valid move validation.
     * Ensures that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) is valid (empty position)
        assertTrue(rules.isValidMove(0, 0), "Position (0, 0) should be valid");
        
        // Test that a move at position (7, 7) is valid (empty position)
        assertTrue(rules.isValidMove(7, 7), "Position (7, 7) should be valid");
        
        // Place a piece at (0, 0) to make it invalid for future moves
        rules.placePiece(1, 0, 0);
        
        // Test that a move at position (0, 0) is now invalid (occupied position)
        assertFalse(rules.isValidMove(0, 0), "Position (0, 0) should be invalid after placing a piece");
        
        // Test that a move at an out-of-bounds position is invalid
        assertFalse(rules.isValidMove(-1, 0), "Out-of-bounds position should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Out-of-bounds position should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Out-of-bounds position should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Out-of-bounds position should be invalid");
    }
}