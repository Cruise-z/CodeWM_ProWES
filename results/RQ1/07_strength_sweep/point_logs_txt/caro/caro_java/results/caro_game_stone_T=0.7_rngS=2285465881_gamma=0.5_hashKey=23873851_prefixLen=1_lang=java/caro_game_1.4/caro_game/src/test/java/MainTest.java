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
 * This test ensures the runtime wiring works correctly and validates
 * one small core rule of the game.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by verifying that the main class
     * can be instantiated and the game can be started and ended without errors.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that we can create a Main instance and call its methods
        Main main = new Main();
        assertNotNull(main);
        
        // Since startGame and endGame currently only print messages,
        // we verify they don't throw exceptions
        assertDoesNotThrow(() -> {
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * Specifically checks that moves within bounds are valid and moves
     * outside bounds are invalid.
     */
    @Test
    public void testMoveValidityRule() {
        // Create a Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test valid moves within the board boundaries
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(9, 9), "Move at (9,9) should be valid");
        assertTrue(rules.isValidMove(18, 18), "Move at (18,18) should be valid");
        
        // Test invalid moves outside the board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(19, 0), "Move at (19,0) should be invalid");
        assertFalse(rules.isValidMove(0, 19), "Move at (0,19) should be invalid");
        
        // Test that occupied positions are invalid
        // Place a symbol at (5,5)
        rules.placeSymbol(5, 5, 'X');
        assertFalse(rules.isValidMove(5, 5), "Move at (5,5) should be invalid after being occupied");
    }
}