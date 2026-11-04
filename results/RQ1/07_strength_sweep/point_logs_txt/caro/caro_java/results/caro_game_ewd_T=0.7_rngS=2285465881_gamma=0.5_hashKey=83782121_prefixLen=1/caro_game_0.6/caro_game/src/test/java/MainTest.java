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
     * can be called without exceptions.
     */
    @Test
    public void testMainRuntimeWiring() {
        // This test ensures that the main method can be invoked
        // without throwing exceptions, verifying basic runtime wiring
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * Specifically tests that moves outside the board boundaries are invalid.
     */
    @Test
    public void testMoveValidityOutsideBoard() {
        // Create a new game instance to test rules
        Game game = new Game();
        
        // Access the rules engine directly to test move validation
        Rules rules = game.getRules();
        
        // Test moves outside the board boundaries
        assertFalse(rules.isValidMove(-1, 0, 'X'), "Move at (-1, 0) should be invalid");
        assertFalse(rules.isValidMove(0, -1, 'O'), "Move at (0, -1) should be invalid");
        assertFalse(rules.isValidMove(3, 0, 'X'), "Move at (3, 0) should be invalid");
        assertFalse(rules.isValidMove(0, 3, 'O'), "Move at (0, 3) should be invalid");
    }
}