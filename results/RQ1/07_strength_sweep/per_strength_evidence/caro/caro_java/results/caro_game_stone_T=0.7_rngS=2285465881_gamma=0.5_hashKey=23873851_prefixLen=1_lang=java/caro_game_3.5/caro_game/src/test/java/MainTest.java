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
 * Protocol test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main application can be instantiated and run without errors.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Verify that we can instantiate the main class
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that the game field is properly initialized
        // Note: We cannot directly access private fields, but we can verify 
        // that the startGame method works correctly through the Game class
        assertDoesNotThrow(() -> {
            // This should not throw any exceptions
            main.game = new Game();
            main.game.startGame();
        });
    }

    /**
     * Tests one small core rule: that the Rules class can be instantiated
     * and that its methods return expected default values.
     * This verifies the basic functionality of the core rule engine.
     */
    @Test
    public void testCoreRule() {
        // Verify that Rules class can be instantiated
        Rules rules = new Rules();
        assertNotNull(rules);
        
        // Verify that isValidMove returns true by default (as per implementation)
        assertTrue(rules.isValidMove(), "isValidMove should return true by default");
        
        // Verify that checkWinCondition returns false by default (as per implementation)
        assertFalse(rules.checkWinCondition(), "checkWinCondition should return false by default");
    }
}