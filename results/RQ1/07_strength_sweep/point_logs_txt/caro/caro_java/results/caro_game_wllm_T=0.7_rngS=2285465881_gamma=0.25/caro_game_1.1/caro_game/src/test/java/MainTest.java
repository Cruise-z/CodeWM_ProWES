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
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main class can be instantiated and run without exception
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: checking that the game rules correctly identify
     * a valid move on an empty board position.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) is valid on an empty board
        assertTrue(rules.isValidMove(0, 0), 
            "Move at position (0, 0) should be valid on an empty board");
        
        // Test that a move at position (14, 14) is valid on an empty board
        assertTrue(rules.isValidMove(14, 14), 
            "Move at position (14, 14) should be valid on an empty board");
        
        // Test that a move at an invalid position (negative row) is invalid
        assertFalse(rules.isValidMove(-1, 0), 
            "Move at negative row should be invalid");
        
        // Test that a move at an invalid position (out of bounds) is invalid
        assertFalse(rules.isValidMove(15, 0), 
            "Move at out-of-bounds row should be invalid");
    }
}