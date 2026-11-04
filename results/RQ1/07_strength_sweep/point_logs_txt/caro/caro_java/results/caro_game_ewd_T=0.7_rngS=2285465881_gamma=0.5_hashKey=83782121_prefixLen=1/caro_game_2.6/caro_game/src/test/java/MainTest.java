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
     * Tests the basic runtime wiring by ensuring the main entry point
     * can be executed without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // This test ensures that the Main class can be instantiated
        // and its main method can be called without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the board.
     * Specifically tests that moves within bounds and on empty positions are valid.
     */
    @Test
    public void testMoveValidity() {
        // Create a game instance to test rules
        Game game = new Game();
        
        // Access the rules through the game
        Rules rules = game.getRules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7), "A move in the center should be valid");
        
        // Test valid move at the edge of the board
        assertTrue(rules.isValidMove(0, 0), "A move at the corner should be valid");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 5), "A move with negative row should be invalid");
        assertFalse(rules.isValidMove(15, 5), "A move beyond board size should be invalid");
        assertFalse(rules.isValidMove(5, -1), "A move with negative column should be invalid");
        assertFalse(rules.isValidMove(5, 15), "A move beyond board column size should be invalid");
        
        // Test invalid move on an occupied position
        rules.placePiece(7, 7, 1);
        assertFalse(rules.isValidMove(7, 7), "A move on an occupied position should be invalid");
    }
}