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
     * Tests the basic runtime wiring by ensuring the main entry point can be called
     * without throwing exceptions and that the game starts and ends properly.
     */
    @Test
    public void testRuntimeWiring() {
        // This test ensures that the main method runs without exceptions
        // and that the basic game flow works as expected
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests a small core rule: valid move validation.
     * Ensures that moves within the board boundaries and on empty cells are valid.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0) which should be valid
        assertTrue(rules.isValidMove(0, 0), "Move at (0, 0) should be valid");
        
        // Test a valid move at position (14, 14) which should be valid
        assertTrue(rules.isValidMove(14, 14), "Move at (14, 14) should be valid");
        
        // Test an invalid move outside the board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1, 0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0, -1) should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Move at (15, 0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Move at (0, 15) should be invalid");
    }
}