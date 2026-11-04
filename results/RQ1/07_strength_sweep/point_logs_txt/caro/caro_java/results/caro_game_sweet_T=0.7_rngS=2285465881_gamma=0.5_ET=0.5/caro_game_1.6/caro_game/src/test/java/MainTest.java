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

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Test class for the Caro game protocol.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring of the game components.
     * Ensures that the Main class can properly instantiate and run the Game.
     */
    @Test
    public void testRuntimeWiring() {
        // Create a new Main instance
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main);
        assertNotNull(main.game);
    }

    /**
     * Tests one small core rule: checking if a move is valid.
     * This test ensures that the Rules class correctly validates moves
     * on an empty board.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) is valid on an empty board
        assertTrue(rules.isValidMove(0, 0));
        
        // Test that a move at position (7, 7) is valid on an empty board
        assertTrue(rules.isValidMove(7, 7));
        
        // Test that a move at position (14, 14) is valid on an empty board
        assertTrue(rules.isValidMove(14, 14));
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 0));
        assertFalse(rules.isValidMove(0, -1));
        assertFalse(rules.isValidMove(15, 0));
        assertFalse(rules.isValidMove(0, 15));
    }
}