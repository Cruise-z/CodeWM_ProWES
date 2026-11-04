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
     * Tests one small core rule: move validation in the Rules class.
     * Verifies that a move is valid when placed on an empty cell.
     */
    @Test
    public void testMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (7, 7) is valid (should be empty initially)
        assertTrue(rules.isValidMove(7, 7), "Move at (7, 7) should be valid");
        
        // Place a move at (7, 7)
        assertTrue(rules.placeMove(7, 7, 'X'), "Should be able to place a move at (7, 7)");
        
        // Test that a move at the same position is now invalid (occupied)
        assertFalse(rules.isValidMove(7, 7), "Move at (7, 7) should be invalid after placement");
    }
}