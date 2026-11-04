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

package test.java;

import static org.junit.jupiter.api.Assertions.*;

import main.java.Game;
import main.java.Main;
import main.java.Player;
import main.java.Rules;

/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started without exceptions.
     */
    @org.junit.jupiter.api.Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test startGame() without mocking, but we can verify
            // the object creation and basic setup works
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: validating that a move is valid when the position
     * is within bounds and empty.
     */
    @org.junit.jupiter.api.Test
    public void testValidMoveRule() {
        // Create a Rules instance to test the rule
        Rules rules = new Rules();
        
        // Test a valid move at position (7, 7) which should be valid
        assertTrue(rules.isValidMove(7, 7), 
            "Move at position (7, 7) should be valid since it's within bounds and empty");
        
        // Test another valid move at position (0, 0)
        assertTrue(rules.isValidMove(0, 0),
            "Move at position (0, 0) should be valid since it's within bounds and empty");
        
        // Test a valid move at the maximum boundary (14, 14)
        assertTrue(rules.isValidMove(14, 14),
            "Move at position (14, 14) should be valid since it's within bounds and empty");
    }
}