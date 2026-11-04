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
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main entry point
     * can be executed without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // This test ensures that the main method can be called
        // and doesn't throw any exceptions during execution
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the board.
     * Specifically tests that a move in a valid position returns true.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) is valid (should be true)
        assertTrue(rules.isValidMove(0, 0), 
            "A move at position (0, 0) should be valid since it's within bounds and unoccupied");
        
        // Test that a move at position (7, 7) is valid (should be true)
        assertTrue(rules.isValidMove(7, 7), 
            "A move at position (7, 7) should be valid since it's within bounds and unoccupied");
        
        // Test that a move at an invalid position (negative row) is invalid (should be false)
        assertFalse(rules.isValidMove(-1, 0), 
            "A move at position (-1, 0) should be invalid since row is out of bounds");
        
        // Test that a move at an invalid position (out of bounds column) is invalid (should be false)
        assertFalse(rules.isValidMove(0, 15), 
            "A move at position (0, 15) should be invalid since column is out of bounds");
    }
}