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
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main entry point
     * can be executed without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Simply verify that the main method can be called
        // This test ensures the runtime entry point works correctly
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the board.
     * Verifies that valid moves return true and invalid moves return false.
     */
    @Test
    public void testMoveValidity() {
        // Create a game instance to test rules
        Game game = new Game();
        
        // Access the rules through the game instance
        Rules rules = game.getRules();
        
        // Test valid move (within board boundaries and unoccupied)
        assertTrue(rules.isValidMove(7, 7), "Valid move at center should return true");
        
        // Test invalid move (out of bounds)
        assertFalse(rules.isValidMove(-1, 5), "Move outside board should return false");
        assertFalse(rules.isValidMove(15, 5), "Move outside board should return false");
        assertFalse(rules.isValidMove(5, -1), "Move outside board should return false");
        assertFalse(rules.isValidMove(5, 15), "Move outside board should return false");
        
        // Test invalid move (occupied position)
        // Place a piece first
        rules.placePiece(1, 7, 7);
        assertFalse(rules.isValidMove(7, 7), "Occupied position should return false");
    }
}