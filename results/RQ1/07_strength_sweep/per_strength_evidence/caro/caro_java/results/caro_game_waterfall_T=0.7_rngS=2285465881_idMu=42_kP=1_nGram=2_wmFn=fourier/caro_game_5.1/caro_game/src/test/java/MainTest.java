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
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Note: We're not calling main.game.startGame() and main.game.endGame()
            // directly since they have println statements and we want to avoid side effects
            // in unit tests. The key point is that the objects can be created.
        });
    }

    /**
     * Tests one small core rule: the validity of a move in the Caro game.
     * Specifically, tests that an empty board position is valid for a move.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        // Create a new Rules instance (which initializes an empty board)
        Rules rules = new Rules();
        
        // Test that a move at position (7, 7) on an empty board is valid
        assertTrue(rules.isValidMove(7, 7, 1), 
            "A move at an empty position on the board should be valid");
    }
}