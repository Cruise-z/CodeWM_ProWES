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
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring of the game components.
     * Ensures that the Main class can properly instantiate and run the Game.
     */
    @Test
    public void testRuntimeWiring() {
        // Create a new instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main);
        assertNotNull(main.game);
    }

    /**
     * Tests one small core rule: valid move validation.
     * Ensures that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance with a small board for testing
        Rules rules = new Rules(5, 3); // 5x5 board, need 3 in a row to win
        
        // Test a valid move at position (0,0) which should be empty
        assertTrue(rules.isValidMove(0, 0));
        
        // Place a stone at (0,0) for player 1
        rules.placeStone(0, 0, 1);
        
        // Test that the same position is now invalid (occupied)
        assertFalse(rules.isValidMove(0, 0));
        
        // Test invalid positions outside the board
        assertFalse(rules.isValidMove(-1, 0));
        assertFalse(rules.isValidMove(0, -1));
        assertFalse(rules.isValidMove(5, 0));
        assertFalse(rules.isValidMove(0, 5));
    }
}