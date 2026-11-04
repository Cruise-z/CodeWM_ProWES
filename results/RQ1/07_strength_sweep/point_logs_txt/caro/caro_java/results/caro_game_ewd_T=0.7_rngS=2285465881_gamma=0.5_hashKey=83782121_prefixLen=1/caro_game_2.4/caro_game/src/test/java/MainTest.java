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
            // Since startGame and endGame are currently stubs, we just verify they can be called
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the board.
     * Specifically tests that moves within bounds on an empty board are valid.
     */
    @Test
    public void testMoveValidity() {
        // Create a new Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test that a move at position (7,7) on an empty board is valid
        assertTrue(rules.isValidMove(7, 7), "A move at center position (7,7) on an empty board should be valid");
        
        // Test that a move at position (0,0) on an empty board is valid
        assertTrue(rules.isValidMove(0, 0), "A move at corner position (0,0) on an empty board should be valid");
        
        // Test that a move at position (14,14) on an empty board is valid
        assertTrue(rules.isValidMove(14, 14), "A move at opposite corner position (14,14) on an empty board should be valid");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 5), "A move at position (-1,5) should be invalid due to out-of-bounds");
        assertFalse(rules.isValidMove(5, -1), "A move at position (5,-1) should be invalid due to out-of-bounds");
        assertFalse(rules.isValidMove(15, 5), "A move at position (15,5) should be invalid due to out-of-bounds");
        assertFalse(rules.isValidMove(5, 15), "A move at position (5,15) should be invalid due to out-of-bounds");
    }
}