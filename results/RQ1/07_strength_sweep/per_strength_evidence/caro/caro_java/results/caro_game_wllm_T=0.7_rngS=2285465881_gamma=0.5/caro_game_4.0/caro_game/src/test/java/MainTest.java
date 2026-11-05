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
     * Tests basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main class can be instantiated and run without exceptions
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main class should run without exceptions: " + e.getMessage());
        }
    }

    /**
     * Tests one small core rule: validating that a move on an empty board is valid.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) on an empty board is valid
        assertTrue("Move at (0, 0) should be valid on an empty board", 
                   rules.isValidMove(0, 0));
        
        // Test that a move at position (7, 7) on an empty board is valid
        assertTrue("Move at (7, 7) should be valid on an empty board", 
                   rules.isValidMove(7, 7));
        
        // Test that a move at position (14, 14) on an empty board is valid
        assertTrue("Move at (14, 14) should be valid on an empty board", 
                   rules.isValidMove(14, 14));
    }

    /**
     * Tests that invalid moves are properly rejected.
     */
    @Test
    public void testInvalidMoveCoordinates() {
        Rules rules = new Rules();
        
        // Test that negative coordinates are invalid
        assertFalse("Move at (-1, 0) should be invalid", rules.isValidMove(-1, 0));
        assertFalse("Move at (0, -1) should be invalid", rules.isValidMove(0, -1));
        
        // Test that coordinates beyond board limits are invalid
        assertFalse("Move at (15, 0) should be invalid", rules.isValidMove(15, 0));
        assertFalse("Move at (0, 15) should be invalid", rules.isValidMove(0, 15));
    }

    /**
     * Tests that moves on occupied positions are rejected.
     */
    @Test
    public void testMoveOnOccupiedPosition() {
        Rules rules = new Rules();
        
        // Make a move at (5, 5)
        rules.makeMove(5, 5, 'X');
        
        // Verify that the same position is now occupied
        assertFalse("Move at (5, 5) should be invalid after being taken", 
                    rules.isValidMove(5, 5));
    }
}