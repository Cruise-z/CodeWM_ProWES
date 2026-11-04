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
 * Protocol-level test for the Caro game implementation.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that the main class can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: validating that a move at a valid position is accepted.
     * This test focuses on the Rules.isValidMove() functionality.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0) which should be valid initially
        assertTrue(rules.isValidMove(0, 0), "Move at (0, 0) should be valid");
        
        // Test a valid move at position (7, 7) which should also be valid initially
        assertTrue(rules.isValidMove(7, 7), "Move at (7, 7) should be valid");
        
        // Test an invalid move outside the board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1, 0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0, -1) should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Move at (15, 0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Move at (0, 15) should be invalid");
    }
}