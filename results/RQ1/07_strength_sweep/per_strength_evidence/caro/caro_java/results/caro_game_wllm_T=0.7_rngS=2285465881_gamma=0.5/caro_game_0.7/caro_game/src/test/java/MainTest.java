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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the main application can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Create main instance and start game
        Main main = new Main();
        main.game = new Game();
        
        // Verify that the game can be started and ended
        main.game.startGame();
        main.game.endGame();
        
        // Basic assertion to ensure the methods were called
        assertTrue(true); // If we reach here, the runtime wiring works
    }

    /**
     * Tests one small core rule: validating a move on the board.
     * This ensures that the rules engine correctly validates moves.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Test a valid move in the center of the board
        boolean isValid = rules.isValidMove(7, 7, 'X');
        assertTrue(isValid, "A move in an empty center position should be valid");
        
        // Test an invalid move - out of bounds
        boolean isInvalidOutOfBounds = rules.isValidMove(15, 7, 'X');
        assertEquals(false, isInvalidOutOfBounds, "A move outside the board should be invalid");
        
        // Test an invalid move - occupied cell
        rules.placeSymbol(7, 7, 'O'); // Place a symbol first
        boolean isInvalidOccupied = rules.isValidMove(7, 7, 'X');
        assertEquals(false, isInvalidOccupied, "A move on an occupied cell should be invalid");
    }
}