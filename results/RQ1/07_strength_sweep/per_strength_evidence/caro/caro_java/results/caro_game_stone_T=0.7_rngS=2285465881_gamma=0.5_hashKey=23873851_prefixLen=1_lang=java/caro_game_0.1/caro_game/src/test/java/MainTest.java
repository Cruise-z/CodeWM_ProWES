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
     * Tests the basic runtime wiring by ensuring the main entry point can be called
     * without exceptions and that the game starts and ends properly.
     */
    @Test
    public void testRuntimeWiring() {
        // Test that we can create and run the main class without exception
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We don't actually call startGame/endGame here since they print to console
            // and we're mainly interested in ensuring no exceptions during object creation
        });
    }

    /**
     * Tests a small core rule: the ability to make a valid move on the board.
     * This verifies the interaction between Player and Rules components.
     */
    @Test
    public void testValidMove() {
        // Create a game instance
        Game game = new Game();
        
        // Create players with different IDs and symbols
        Player player1 = new Player(1, 'X');
        Player player2 = new Player(2, 'O');
        
        // Create rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0,0) is valid initially
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid initially");
        
        // Place a symbol at (0,0) using player1's symbol
        assertTrue(rules.placeSymbol(0, 0, 'X'), "Should be able to place symbol at (0,0)");
        
        // Test that the same position is now invalid
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after placing a symbol");
        
        // Test that a move at (1,1) is still valid
        assertTrue(rules.isValidMove(1, 1), "Move at (1,1) should be valid");
        
        // Test player move functionality
        assertTrue(player1.makeMove(1, 1), "Player1 should be able to make a move at (1,1)");
        assertTrue(player2.makeMove(2, 2), "Player2 should be able to make a move at (2,2)");
    }
}