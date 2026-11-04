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
     * Tests one small core rule: the validity of moves on the board.
     * Specifically checks that moves within bounds are valid when the position is empty,
     * and invalid when the position is occupied.
     */
    @Test
    public void testMoveValidity() {
        // Create a new Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test that a move at position (0,0) is valid when the board is empty
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid on an empty board");
        
        // Place a piece at (0,0) to occupy the position
        rules.placePiece(0, 0);
        
        // Test that a move at position (0,0) is now invalid because it's occupied
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after placing a piece");
        
        // Test that a move at a position outside the board is invalid
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid (out of bounds)");
    }
}