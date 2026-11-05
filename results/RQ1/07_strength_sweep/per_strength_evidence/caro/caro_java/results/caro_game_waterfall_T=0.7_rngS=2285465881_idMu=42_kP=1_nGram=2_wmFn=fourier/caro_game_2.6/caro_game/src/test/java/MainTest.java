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
     * Tests one small core rule: move validation.
     * Verifies that valid moves are correctly identified as valid.
     */
    @Test
    public void testMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0)
        assertTrue(rules.isValidMove(0, 0), "Move at (0, 0) should be valid");
        
        // Test an invalid move at position (-1, 0) - out of bounds
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1, 0) should be invalid");
        
        // Test an invalid move at position (15, 15) - out of bounds
        assertFalse(rules.isValidMove(15, 15), "Move at (15, 15) should be invalid");
        
        // Make a move and verify it's no longer valid
        rules.placeStone(0, 0);
        assertFalse(rules.isValidMove(0, 0), "Move at (0, 0) should be invalid after being taken");
    }
}