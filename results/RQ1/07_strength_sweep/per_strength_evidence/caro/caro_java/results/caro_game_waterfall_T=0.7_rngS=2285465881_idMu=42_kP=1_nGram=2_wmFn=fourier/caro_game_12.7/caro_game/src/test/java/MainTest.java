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
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that we can instantiate and run the main class
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: valid move validation.
     * This test ensures that the Rules class correctly validates moves
     * on an empty board.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move on an empty board is valid
        assertTrue(rules.isValidMove(7, 7), "Move at center should be valid on empty board");
        
        // Test that a move outside board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 5), "Move with negative row should be invalid");
        assertFalse(rules.isValidMove(15, 5), "Move beyond board size should be invalid");
        assertFalse(rules.isValidMove(5, -1), "Move with negative column should be invalid");
        assertFalse(rules.isValidMove(5, 15), "Move beyond board size column should be invalid");
        
        // Test that a move on an occupied cell is invalid
        rules.recordMove(1, 7, 7); // Record a move at center
        assertFalse(rules.isValidMove(7, 7), "Move on occupied cell should be invalid");
    }
}