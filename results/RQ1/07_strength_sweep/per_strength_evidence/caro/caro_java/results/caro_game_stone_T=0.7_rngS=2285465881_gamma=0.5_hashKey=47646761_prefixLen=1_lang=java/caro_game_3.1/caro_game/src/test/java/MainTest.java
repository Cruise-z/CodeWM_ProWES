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
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the Main class can be instantiated
     * and the game lifecycle methods can be called without exceptions.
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
     * Tests one small core rule: valid move validation in the Rules class.
     * Specifically checks that a valid move on an empty board position returns true.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test a valid move on an empty board position
        boolean isValid = rules.isValidMove(7, 7, 'X');
        assertTrue(isValid, "A move on an empty board position should be valid");
        
        // Test that placing a mark updates the board correctly
        rules.makeMove(7, 7, 'X');
        assertEquals('X', rules.getBoard()[7][7], "The board should be updated with the player's mark");
        
        // Test that a move on an occupied position is invalid
        boolean isInvalid = rules.isValidMove(7, 7, 'O');
        assertFalse(isInvalid, "A move on an occupied board position should be invalid");
    }
}