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
 * This test verifies the runtime wiring and a simple core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that we can create a Main instance and call its methods
        Main main = new Main();
        assertNotNull(main);
        
        // Since startGame and endGame don't have side effects in this basic implementation,
        // we just verify they can be called without throwing exceptions
        assertDoesNotThrow(() -> {
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests a small core rule: the validity of moves on the game board.
     * This verifies that the Rules class correctly identifies valid and invalid moves.
     */
    @Test
    public void testCoreRuleMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test valid moves within bounds
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(1, 1), "Move at (1,1) should be valid");
        assertTrue(rules.isValidMove(2, 2), "Move at (2,2) should be valid");
        
        // Test invalid moves outside bounds
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(3, 0), "Move at (3,0) should be invalid");
        assertFalse(rules.isValidMove(0, 3), "Move at (0,3) should be invalid");
        
        // Test invalid moves on occupied positions
        rules.makeMove(0, 0, 'X'); // Occupy position (0,0)
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after being occupied");
    }
}