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
     * Tests one small core rule: the validity of moves on the game board.
     * This ensures that the Rules class correctly identifies valid and invalid moves.
     */
    @Test
    public void testMoveValidity() {
        // Create a new Rules instance to test
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7), "A move in the center should be valid");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 5), "Move outside board should be invalid");
        assertFalse(rules.isValidMove(15, 5), "Move outside board should be invalid");
        assertFalse(rules.isValidMove(5, -1), "Move outside board should be invalid");
        assertFalse(rules.isValidMove(5, 15), "Move outside board should be invalid");
        
        // Test invalid move on occupied cell
        rules.placeMove(7, 7); // Place a move
        assertFalse(rules.isValidMove(7, 7), "Move on occupied cell should be invalid");
    }
}