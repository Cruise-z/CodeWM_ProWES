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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Test that Main can be instantiated and run without throwing exceptions
        Main main = new Main();
        // Since main() is static, we directly test the logic inside it
        main.game = new Game();
        main.game.startGame();
        main.game.endGame();
    }

    /**
     * Tests one small core rule: validating moves on the game board.
     * This ensures the Rules class correctly identifies valid and invalid moves.
     */
    @Test
    public void testMoveValidation() {
        // Create a Rules instance
        Rules rules = new Rules();

        // Test valid moves (within bounds and empty cell)
        assertTrue("Valid move at (0,0) should be accepted", rules.isValidMove(0, 0));
        assertTrue("Valid move at (7,7) should be accepted", rules.isValidMove(7, 7));

        // Make a move to occupy a cell
        rules.placeStone(0, 0);

        // Test invalid moves (out of bounds)
        assertFalse("Move at (-1,0) should be rejected", rules.isValidMove(-1, 0));
        assertFalse("Move at (0,-1) should be rejected", rules.isValidMove(0, -1));
        assertFalse("Move at (15,0) should be rejected", rules.isValidMove(15, 0));
        assertFalse("Move at (0,15) should be rejected", rules.isValidMove(0, 15));

        // Test invalid move (occupied cell)
        assertFalse("Move at (0,0) should be rejected as it's occupied", rules.isValidMove(0, 0));
    }
}