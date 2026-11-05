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
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainApplicationStartup() {
        // Create an instance of Main to test the runtime wiring
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game instance should be initialized");
    }

    /**
     * Tests the basic functionality of the Rules class.
     * Specifically tests that a valid move is correctly identified.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test a valid move at position (7, 7)
        boolean result = rules.isValidMove(7, 7, 'X');
        assertTrue(result, "A move at an empty position should be valid");
        
        // Test an invalid move at a position that's out of bounds
        result = rules.isValidMove(15, 7, 'X');
        assertFalse(result, "A move outside the board should be invalid");
        
        // Test an invalid move at a position that's already occupied
        rules.placePiece(7, 7, 'O');
        result = rules.isValidMove(7, 7, 'X');
        assertFalse(result, "A move on an occupied position should be invalid");
        
        // Test an invalid player symbol
        result = rules.isValidMove(7, 8, 'Z');
        assertFalse(result, "A move with an invalid player symbol should be invalid");
    }
}