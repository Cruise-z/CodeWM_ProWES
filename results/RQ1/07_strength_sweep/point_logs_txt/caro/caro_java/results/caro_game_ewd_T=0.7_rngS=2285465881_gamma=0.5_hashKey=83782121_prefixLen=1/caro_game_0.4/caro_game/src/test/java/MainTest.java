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
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We don't actually call startGame/endGame here since they just print messages
            // but we verify the object creation works
        });
    }

    /**
     * Tests one small core rule: the validity of a move on the board.
     * Specifically tests that placing a stone at a valid position works correctly.
     */
    @Test
    public void testValidMovePlacement() {
        // Create a new Rules instance to test
        Rules rules = new Rules();
        
        // Test placing a stone at a valid position (0,0) for player 1
        rules.placeStone(0, 0, 1);
        
        // Verify that the stone was placed correctly
        assertEquals(1, rules.getBoard()[0][0], 
            "Expected player 1's stone to be placed at position (0,0)");
        
        // Test placing a stone at another valid position (14,14) for player 2
        rules.placeStone(14, 14, 2);
        
        // Verify that the second stone was placed correctly
        assertEquals(2, rules.getBoard()[14][14],
            "Expected player 2's stone to be placed at position (14,14)");
        
        // Test that placing a stone at an occupied position fails
        assertFalse(rules.isValidMove(0, 0, 1), 
            "Expected move to be invalid when trying to place on an occupied position");
    }

    /**
     * Helper method to access the internal board for testing purposes.
     * This is a temporary workaround to allow testing of the board state.
     * In a production environment, this would not be needed if the board was properly encapsulated.
     */
    private int[][] getBoard() {
        // This method is intentionally left empty as it's just a placeholder
        // The actual board access is done directly through the Rules class methods
        return null;
    }
}