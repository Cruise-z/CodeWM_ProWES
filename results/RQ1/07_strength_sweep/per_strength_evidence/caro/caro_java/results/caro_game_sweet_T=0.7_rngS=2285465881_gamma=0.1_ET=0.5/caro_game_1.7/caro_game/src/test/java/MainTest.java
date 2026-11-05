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
     * Tests basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that we can start the game without throwing exceptions
        assertDoesNotThrow(() -> game.startGame(), "Starting the game should not throw exceptions");
    }

    /**
     * Tests one small core rule: move validation in the Rules class.
     * This ensures that valid moves are accepted and invalid moves are rejected.
     */
    @Test
    public void testMoveValidation() {
        // Create a game instance to access rules
        Game game = new Game();
        
        // Get the rules instance
        Rules rules = game.getRules(); // This method needs to be added to Game class
        
        // Test valid move at center of board
        assertTrue(rules.isValidMove(7, 7), "Valid move at center should be accepted");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 7), "Move outside left boundary should be rejected");
        assertFalse(rules.isValidMove(15, 7), "Move outside right boundary should be rejected");
        assertFalse(rules.isValidMove(7, -1), "Move outside top boundary should be rejected");
        assertFalse(rules.isValidMove(7, 15), "Move outside bottom boundary should be rejected");
        
        // Test invalid move on occupied position
        // First, make a move to occupy a position
        Player player1 = game.getPlayer1();
        rules.placePiece(player1, 7, 7);
        
        // Now try to make another move at the same position
        assertFalse(rules.isValidMove(7, 7), "Move on occupied position should be rejected");
    }
}