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
     * Tests that the main application can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // This test ensures that the Main class can be instantiated and its main method
        // can be called without throwing exceptions. It's a basic smoke test.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests a basic core rule: move validation.
     * Verifies that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testBasicMoveValidation() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0,0) is valid (empty board)
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid on an empty board");
        
        // Test that a move at position (18,18) is valid (empty board)
        assertTrue(rules.isValidMove(18, 18), "Move at (18,18) should be valid on an empty board");
        
        // Test that a move at invalid position (-1, 0) is invalid
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1, 0) should be invalid");
        
        // Test that a move at invalid position (0, 19) is invalid
        assertFalse(rules.isValidMove(0, 19), "Move at (0, 19) should be invalid");
        
        // Place a piece at (9, 9) for player 1
        rules.makeMove(9, 9, 1);
        
        // Test that the same position is now invalid
        assertFalse(rules.isValidMove(9, 9), "Move at (9, 9) should be invalid after being occupied");
    }
}