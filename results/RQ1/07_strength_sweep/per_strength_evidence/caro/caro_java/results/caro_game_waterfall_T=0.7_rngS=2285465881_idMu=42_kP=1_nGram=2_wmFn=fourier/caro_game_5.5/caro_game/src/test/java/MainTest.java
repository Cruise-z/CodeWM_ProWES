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
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: the validity of a move in the Caro game.
     * Specifically tests that placing a piece at a valid position on an empty board returns true.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        // Given
        Rules rules = new Rules();
        int row = 7;
        int col = 7;
        int player = 1;

        // When
        boolean isValid = rules.isValidMove(row, col, player);

        // Then
        assertTrue(isValid, "A move at the center of an empty board should be valid");
    }

    /**
     * Tests one small core rule: the validity of a move in the Caro game.
     * Specifically tests that placing a piece at an occupied position returns false.
     */
    @Test
    public void testInvalidMoveOnOccupiedPosition() {
        // Given
        Rules rules = new Rules();
        int row = 0;
        int col = 0;
        int player = 1;

        // Place a piece at the position first
        rules.isValidMove(row, col, player);

        // When
        boolean isValid = rules.isValidMove(row, col, player);

        // Then
        assertFalse(isValid, "A move at an occupied position should be invalid");
    }
}