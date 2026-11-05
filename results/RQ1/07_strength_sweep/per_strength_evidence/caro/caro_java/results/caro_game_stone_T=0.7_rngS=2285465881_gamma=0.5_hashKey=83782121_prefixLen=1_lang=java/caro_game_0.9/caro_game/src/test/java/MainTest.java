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
 * Test class for the Caro game protocol.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and run without exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Since startGame and endGame are currently stubs, we just verify they don't throw
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: the validity of a move in the Rules class.
     * Specifically tests that a valid move returns true when the position is
     * within bounds, unoccupied, and the player is correct.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0) for player 'X'
        assertTrue(rules.isValidMove(0, 0, 'X'), 
            "A move at an unoccupied position should be valid for the current player");
        
        // Test that a move at an occupied position is invalid
        rules.recordMove(0, 0, 'X'); // Place a piece
        assertFalse(rules.isValidMove(0, 0, 'O'), 
            "A move at an occupied position should be invalid");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 0, 'O'), 
            "A move outside the board should be invalid");
        assertFalse(rules.isValidMove(0, -1, 'O'), 
            "A move outside the board should be invalid");
        assertFalse(rules.isValidMove(Rules.DEFAULT_BOARD_SIZE, 0, 'O'), 
            "A move outside the board should be invalid");
        assertFalse(rules.isValidMove(0, Rules.DEFAULT_BOARD_SIZE, 'O'), 
            "A move outside the board should be invalid");
    }
}