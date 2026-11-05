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
     * Test that the main application can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainApplicationStartup() {
        // Create an instance of Main to test the runtime wiring
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game should be initialized in Main");
        
        // Verify that we can call startGame and endGame without exceptions
        assertDoesNotThrow(() -> main.game.startGame(), "startGame should not throw exception");
        assertDoesNotThrow(() -> main.game.endGame(), "endGame should not throw exception");
    }

    /**
     * Test a small core rule: valid move validation.
     * This verifies the basic functionality of the Rules class.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test valid move at position (0, 0)
        assertTrue(rules.isValidMove(0, 0, 'X'), "Move at (0,0) should be valid for player X");
        
        // Test invalid move at already occupied position
        rules.recordMove(0, 0, 'X'); // Occupy the position
        assertFalse(rules.isValidMove(0, 0, 'O'), "Move at (0,0) should be invalid after being occupied");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 0, 'X'), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1, 'X'), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(19, 0, 'X'), "Move at (19,0) should be invalid");
        assertFalse(rules.isValidMove(0, 19, 'X'), "Move at (0,19) should be invalid");
        
        // Test valid move with different player
        assertTrue(rules.isValidMove(1, 1, 'O'), "Move at (1,1) should be valid for player O");
    }
}