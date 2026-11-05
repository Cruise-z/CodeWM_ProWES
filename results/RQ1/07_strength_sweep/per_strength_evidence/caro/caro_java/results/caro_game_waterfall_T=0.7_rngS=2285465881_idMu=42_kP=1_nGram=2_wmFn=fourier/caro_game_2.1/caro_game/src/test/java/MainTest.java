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
     * Ensures that valid moves are correctly identified as valid.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0)
        assertTrue(rules.isValidMove(0, 0), "Move at (0, 0) should be valid");
        
        // Test another valid move at position (9, 9)
        assertTrue(rules.isValidMove(9, 9), "Move at (9, 9) should be valid");
        
        // Test a valid move at the last position (18, 18)
        assertTrue(rules.isValidMove(18, 18), "Move at (18, 18) should be valid");
    }
}