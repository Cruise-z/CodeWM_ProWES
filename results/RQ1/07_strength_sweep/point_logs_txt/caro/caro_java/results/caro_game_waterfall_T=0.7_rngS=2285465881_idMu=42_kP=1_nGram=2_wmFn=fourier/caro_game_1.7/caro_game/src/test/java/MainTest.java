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
     * Tests basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without throwing exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and run without exception
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: move validation.
     * Verifies that the Rules class correctly validates moves on the board.
     */
    @Test
    public void testMoveValidationRule() {
        // Create a new Rules instance with default board size
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7, 'X'), 
            "Valid move in center should be accepted");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 5, 'X'),
            "Move outside board horizontally should be rejected");
        assertFalse(rules.isValidMove(5, 15, 'X'),
            "Move outside board vertically should be rejected");
        
        // Test invalid move on occupied cell
        rules.makeMove(7, 7, 'X'); // Place a move
        assertFalse(rules.isValidMove(7, 7, 'O'),
            "Move on occupied cell should be rejected");
    }
}