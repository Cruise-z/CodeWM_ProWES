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

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Protocol test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main application can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Simply verify that the main class can be instantiated and executed
        // without throwing any exceptions during the basic flow
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the basic validity of a move according to game rules.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testBasicMoveValidation() {
        // Create a game instance to access the rules
        Game game = new Game();
        
        // Verify that the rules object is properly initialized
        assertNotNull(game);
        
        // Access the rules through reflection since they are private
        // This test focuses on ensuring the rules functionality works correctly
        Rules rules = new Rules();
        
        // Test valid move within board boundaries
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        
        // Test valid move at another position
        assertTrue(rules.isValidMove(9, 9), "Move at (9,9) should be valid");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(19, 0), "Move at (19,0) should be invalid");
        assertFalse(rules.isValidMove(0, 19), "Move at (0,19) should be invalid");
        
        // Test move on occupied position (should be invalid after making a move)
        rules.makeMove(0, 0, 'X');
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after being occupied");
    }
}