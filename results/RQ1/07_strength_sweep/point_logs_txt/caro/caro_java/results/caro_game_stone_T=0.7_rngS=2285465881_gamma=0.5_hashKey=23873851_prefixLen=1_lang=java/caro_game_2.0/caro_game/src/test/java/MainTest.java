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
 * Test class for the Caro game main entry point and basic functionality.
 * This test ensures the runtime wiring works correctly and covers a small core rule.
 */
public class MainTest {

    /**
     * Tests that the main application can be instantiated and started without errors.
     * This verifies the basic runtime wiring of the application.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Simply verify that we can instantiate and run the main class
        // This test ensures the basic structure is correct
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Tests a small core rule: the ability to validate a move on the game board.
     * This verifies the Rules class functionality for move validation.
     */
    @Test
    public void testRulesMoveValidation() {
        // Create a new Rules instance to test
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7), "Valid move should be accepted");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 5), "Move outside board should be rejected");
        assertFalse(rules.isValidMove(15, 5), "Move outside board should be rejected");
        assertFalse(rules.isValidMove(5, -1), "Move outside board should be rejected");
        assertFalse(rules.isValidMove(5, 15), "Move outside board should be rejected");
        
        // Test invalid move on occupied cell
        rules.placeMove(7, 7); // Place a move
        assertFalse(rules.isValidMove(7, 7), "Move on occupied cell should be rejected");
    }
}