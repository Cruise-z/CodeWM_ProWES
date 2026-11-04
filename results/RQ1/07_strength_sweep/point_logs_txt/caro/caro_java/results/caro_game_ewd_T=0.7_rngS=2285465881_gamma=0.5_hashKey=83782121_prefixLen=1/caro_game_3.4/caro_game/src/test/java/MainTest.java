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
            // Since startGame and endGame are currently stubs,
            // we just verify the objects can be created and methods called
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the board.
     * Specifically tests that a move in a valid position returns true.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (7, 7) is valid (should be true)
        assertTrue(rules.isValidMove(7, 7), 
            "A move at position (7, 7) should be valid since it's within bounds and the cell is empty");
        
        // Place a stone at (7, 7) to make it occupied
        rules.placeStone(7, 7, "Player 1");
        
        // Test that a move at the same position (7, 7) is now invalid (should be false)
        assertFalse(rules.isValidMove(7, 7),
            "A move at position (7, 7) should be invalid after placing a stone there");
        
        // Test that a move at an out-of-bounds position is invalid (should be false)
        assertFalse(rules.isValidMove(-1, 5),
            "A move at an out-of-bounds position should be invalid");
        
        assertFalse(rules.isValidMove(15, 5),
            "A move at an out-of-bounds position should be invalid");
        
        assertFalse(rules.isValidMove(5, -1),
            "A move at an out-of-bounds position should be invalid");
        
        assertFalse(rules.isValidMove(5, 15),
            "A move at an out-of-bounds position should be invalid");
    }
}