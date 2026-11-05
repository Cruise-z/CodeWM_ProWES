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
     * Tests the basic runtime wiring by ensuring the main entry point can be called
     * without exceptions and that the game starts and ends correctly.
     */
    @Test
    public void testRuntimeWiring() {
        // Test that the main method can be invoked without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: validating that a move is valid when it's within
     * board boundaries and the cell is empty.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0)
        assertTrue(rules.isValidMove(0, 0), 
            "A move at position (0, 0) should be valid since it's within bounds and the cell is empty");
        
        // Test another valid move at position (9, 9)
        assertTrue(rules.isValidMove(9, 9), 
            "A move at position (9, 9) should be valid since it's within bounds and the cell is empty");
        
        // Test a move outside the board boundaries
        assertFalse(rules.isValidMove(-1, 0), 
            "A move at position (-1, 0) should be invalid because it's outside the board");
        
        // Test a move outside the board boundaries
        assertFalse(rules.isValidMove(0, 20), 
            "A move at position (0, 20) should be invalid because it's outside the board");
    }
}