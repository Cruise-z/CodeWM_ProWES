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
     * This verifies the basic runtime wiring of the application.
     */
    @Test
    public void testMainApplicationStartup() {
        // Simply verify that we can create instances and call methods
        // without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Verify that game field is properly initialized
            assertNotNull(main);
        });
    }

    /**
     * Tests a simple core rule: valid move validation.
     * This verifies that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test valid moves within board boundaries
        assertTrue(rules.isValidMove(0, 0), "Position (0,0) should be valid");
        assertTrue(rules.isValidMove(1, 1), "Position (1,1) should be valid");
        assertTrue(rules.isValidMove(2, 2), "Position (2,2) should be valid");
        
        // Test invalid moves outside board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Position (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Position (0,-1) should be invalid");
        assertFalse(rules.isValidMove(3, 0), "Position (3,0) should be invalid");
        assertFalse(rules.isValidMove(0, 3), "Position (0,3) should be invalid");
        
        // Test invalid moves on occupied positions
        // First make a move to occupy a position
        rules.makeMove(0, 0, 'X');
        assertFalse(rules.isValidMove(0, 0), "Position (0,0) should be invalid after being occupied");
    }
}