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
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: valid move validation.
     * Ensures that moves within the board boundaries and on empty positions are valid.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0) which should be valid
        assertTrue(rules.isValidMove(0, 0), "Move at (0, 0) should be valid");
        
        // Test a valid move at position (14, 14) which should also be valid
        assertTrue(rules.isValidMove(14, 14), "Move at (14, 14) should be valid");
        
        // Make a move at (7, 7) to occupy that position
        Player player = new Player(1);
        player.makeMove(7, 7);
        
        // Now try to make another move at the same position, which should be invalid
        assertFalse(rules.isValidMove(7, 7), "Move at (7, 7) should be invalid after being occupied");
    }
}