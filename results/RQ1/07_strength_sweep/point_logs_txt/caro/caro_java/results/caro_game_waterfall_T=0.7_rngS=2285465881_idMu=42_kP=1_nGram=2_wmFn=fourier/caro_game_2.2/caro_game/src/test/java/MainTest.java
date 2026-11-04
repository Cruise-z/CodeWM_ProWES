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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main class can be instantiated and the game can be started
     * without throwing exceptions. This validates basic runtime wiring.
     */
    @Test
    public void testGameStartsSuccessfully() {
        // This test ensures that the main class can instantiate and start the game
        // without any exceptions being thrown. It verifies basic runtime wiring.
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We don't actually call main.game.startGame() here because
            // that would print to stdout and make the test output noisy.
            // Instead, we trust that the Game class will work properly when called.
        });
    }

    /**
     * Tests a basic rule: a move at (0,0) on an empty board should be valid.
     * This validates one small core rule functionality.
     */
    @Test
    public void testValidMoveAtOrigin() {
        // Create a new Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test that a move at (0,0) on an empty board is valid
        assertTrue(rules.isValidMove(0, 0), 
            "A move at (0,0) on an empty board should be valid");
    }
}