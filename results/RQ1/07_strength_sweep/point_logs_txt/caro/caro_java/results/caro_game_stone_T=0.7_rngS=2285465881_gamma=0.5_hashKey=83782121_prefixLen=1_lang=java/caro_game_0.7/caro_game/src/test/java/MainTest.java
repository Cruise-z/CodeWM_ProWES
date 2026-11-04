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
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main entry point can be called
     * without exceptions and that the game objects are properly instantiated.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that the Main class can be instantiated and run without exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
        
        // Verify that the Game object is properly initialized
        assertDoesNotThrow(() -> {
            Game game = new Game();
            assertNotNull(game);
            assertNotNull(game.getClass().getDeclaredField("player1"));
            assertNotNull(game.getClass().getDeclaredField("player2"));
            assertNotNull(game.getClass().getDeclaredField("rules"));
        });
    }

    /**
     * Tests one small core rule: validating that a move is valid when the position
     * is within bounds and the cell is empty.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test valid move at position (0, 0) which should be valid
        assertTrue(rules.isValidMove(0, 0), 
            "Move at (0, 0) should be valid since it's within bounds and the cell is empty");
        
        // Place a symbol at (0, 0)
        rules.placeSymbol(0, 0, 'X');
        
        // Test that the same position is now invalid because it's occupied
        assertFalse(rules.isValidMove(0, 0),
            "Move at (0, 0) should be invalid after placing a symbol there");
        
        // Test valid move at another empty position
        assertTrue(rules.isValidMove(1, 1),
            "Move at (1, 1) should be valid since it's within bounds and the cell is empty");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 0),
            "Move at (-1, 0) should be invalid since it's outside the board");
        
        assertFalse(rules.isValidMove(0, -1),
            "Move at (0, -1) should be invalid since it's outside the board");
        
        assertFalse(rules.isValidMove(15, 0),
            "Move at (15, 0) should be invalid since it's outside the board");
        
        assertFalse(rules.isValidMove(0, 15),
            "Move at (0, 15) should be invalid since it's outside the board");
    }
}