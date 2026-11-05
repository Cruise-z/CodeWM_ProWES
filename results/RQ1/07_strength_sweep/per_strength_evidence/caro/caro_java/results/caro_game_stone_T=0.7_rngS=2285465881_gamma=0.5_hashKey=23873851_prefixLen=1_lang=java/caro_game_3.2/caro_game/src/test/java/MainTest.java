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
 * Protocol test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the main class can be instantiated and the game can be started.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Verify that Main class can be instantiated without exception
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
        
        // Verify that Game can be instantiated without exception
        assertDoesNotThrow(() -> {
            Game game = new Game();
            assertNotNull(game);
        });
    }

    /**
     * Test the basic functionality of the Rules class.
     * This verifies one small core rule: move validation.
     */
    @Test
    public void testRulesMoveValidation() {
        // Create a new rules instance with default board size
        Rules rules = new Rules();
        
        // Test valid move
        assertTrue(rules.isValidMove(0, 0, 'X'), 
            "Valid move at (0,0) with 'X' should be accepted");
        
        // Test move outside board boundaries
        assertFalse(rules.isValidMove(-1, 0, 'X'), 
            "Move at (-1,0) should be rejected");
        assertFalse(rules.isValidMove(0, 15, 'X'), 
            "Move at (0,15) should be rejected");
        
        // Test move on occupied cell
        rules.makeMove(0, 0, 'X');
        assertFalse(rules.isValidMove(0, 0, 'O'), 
            "Move at (0,0) should be rejected when already occupied");
        
        // Test invalid player symbol
        assertFalse(rules.isValidMove(1, 1, 'Z'), 
            "Move with invalid symbol 'Z' should be rejected");
    }
}