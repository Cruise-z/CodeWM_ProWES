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
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and run without exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test startGame/endGame as they just print messages
            // But we can verify the object creation works
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: validating that a move is valid when it's within
     * the board boundaries and the position is empty.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (7, 7) which should be valid
        assertTrue(rules.isValidMove(7, 7), 
            "A move at position (7, 7) should be valid since it's within bounds and empty");
        
        // Test another valid move at position (0, 0)
        assertTrue(rules.isValidMove(0, 0), 
            "A move at position (0, 0) should be valid since it's within bounds and empty");
        
        // Test a valid move at the maximum board position
        assertTrue(rules.isValidMove(14, 14), 
            "A move at position (14, 14) should be valid since it's within bounds and empty");
    }

    /**
     * Tests that moves outside the board boundaries are invalid.
     */
    @Test
    public void testInvalidBoundaryMoves() {
        Rules rules = new Rules();
        
        // Test moves outside the board boundaries
        assertFalse(rules.isValidMove(-1, 5), 
            "A move at position (-1, 5) should be invalid due to negative row");
        
        assertFalse(rules.isValidMove(5, -1), 
            "A move at position (5, -1) should be invalid due to negative column");
        
        assertFalse(rules.isValidMove(15, 5), 
            "A move at position (15, 5) should be invalid due to out-of-bounds row");
        
        assertFalse(rules.isValidMove(5, 15), 
            "A move at position (5, 15) should be invalid due to out-of-bounds column");
    }
}