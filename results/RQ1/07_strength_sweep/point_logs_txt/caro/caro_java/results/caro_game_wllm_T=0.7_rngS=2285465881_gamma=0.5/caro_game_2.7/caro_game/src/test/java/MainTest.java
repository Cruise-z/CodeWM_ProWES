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

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main application can be initialized and run without exceptions.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testMainApplicationInitialization() {
        // Simply test that main can be called without throwing exceptions
        // The actual game logic is tested separately
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main application should not throw exception during initialization: " + e.getMessage());
        }
    }

    /**
     * Tests the core rule: isValidMove returns false for invalid coordinates.
     * This validates one small core rule functionality.
     */
    @Test
    public void testIsValidMoveWithInvalidCoordinates() {
        Rules rules = new Rules();
        
        // Test coordinates outside the board boundaries
        assertFalse("Move at (-1, 0) should be invalid", rules.isValidMove(-1, 0));
        assertFalse("Move at (0, -1) should be invalid", rules.isValidMove(0, -1));
        assertFalse("Move at (15, 0) should be invalid", rules.isValidMove(15, 0));
        assertFalse("Move at (0, 15) should be invalid", rules.isValidMove(0, 15));
        assertFalse("Move at (16, 16) should be invalid", rules.isValidMove(16, 16));
    }

    /**
     * Tests the core rule: isValidMove returns true for valid coordinates on empty board.
     * This validates one small core rule functionality.
     */
    @Test
    public void testIsValidMoveWithValidCoordinates() {
        Rules rules = new Rules();
        
        // Test coordinates within the board boundaries on an empty board
        assertTrue("Move at (0, 0) should be valid", rules.isValidMove(0, 0));
        assertTrue("Move at (7, 7) should be valid", rules.isValidMove(7, 7));
        assertTrue("Move at (14, 14) should be valid", rules.isValidMove(14, 14));
    }

    /**
     * Tests the core rule: isValidMove returns false for occupied positions.
     * This validates one small core rule functionality.
     */
    @Test
    public void testIsValidMoveWithOccupiedPosition() {
        Rules rules = new Rules();
        
        // Make a move to occupy a position
        rules.makeMove(7, 7, 'X');
        
        // Verify that the same position is now invalid
        assertFalse("Move at (7, 7) should be invalid after being occupied", 
                   rules.isValidMove(7, 7));
    }

    /**
     * Tests that the Game class can be instantiated and started without exceptions.
     * This validates the basic game orchestration.
     */
    @Test
    public void testGameStart() {
        Game game = new Game();
        try {
            game.startGame();
        } catch (Exception e) {
            fail("Game should start without exceptions: " + e.getMessage());
        }
    }

    /**
     * Tests that the Player class can be instantiated and make a move without exceptions.
     * This validates the player entity functionality.
     */
    @Test
    public void testPlayerMove() {
        Player player = new Player("Test Player");
        try {
            player.makeMove(7, 7);
        } catch (Exception e) {
            fail("Player should be able to make a move without exceptions: " + e.getMessage());
        }
    }
}