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
        // Verify that we can instantiate the main class and start/end the game
        Main main = new Main();
        assertNotNull(main);
        
        // Note: We cannot directly test startGame() and endGame() behavior
        // since they only print to console. The actual functionality
        // would be tested through integration tests or more detailed unit tests.
    }

    /**
     * Tests one small core rule: move validation.
     * Specifically tests that an invalid move (outside board) is rejected.
     */
    @Test
    public void testMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test an invalid move outside the board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Move at row -1 should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at column -1 should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Move at row 15 should be invalid (board size is 15)");
        assertFalse(rules.isValidMove(0, 15), "Move at column 15 should be invalid (board size is 15)");
        
        // Test a valid move at the center of the board
        assertTrue(rules.isValidMove(7, 7), "Move at center (7,7) should be valid");
    }
}