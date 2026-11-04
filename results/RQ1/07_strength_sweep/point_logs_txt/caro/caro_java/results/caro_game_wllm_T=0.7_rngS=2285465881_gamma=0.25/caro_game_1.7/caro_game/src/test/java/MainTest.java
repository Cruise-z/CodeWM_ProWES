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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main application can be initialized and run without exceptions.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testMainApplicationInitialization() {
        // This test ensures that the Main class can be instantiated and run
        // without throwing any exceptions during the basic initialization process.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests a basic core rule: checking if a move is valid on an empty board.
     * This verifies the functionality of the Rules class.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        // Create a new Rules instance to test the game rules
        Rules rules = new Rules();
        
        // Test that a move at position (7, 7) is valid on an empty board
        assertTrue(rules.isValidMove(7, 7), 
            "A move at position (7, 7) should be valid on an empty board");
        
        // Test that a move at position (0, 0) is also valid
        assertTrue(rules.isValidMove(0, 0), 
            "A move at position (0, 0) should be valid on an empty board");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 5), 
            "A move at position (-1, 5) should be invalid due to out-of-bounds");
        
        assertFalse(rules.isValidMove(15, 5), 
            "A move at position (15, 5) should be invalid due to out-of-bounds");
        
        assertFalse(rules.isValidMove(5, -1), 
            "A move at position (5, -1) should be invalid due to out-of-bounds");
        
        assertFalse(rules.isValidMove(5, 15), 
            "A move at position (5, 15) should be invalid due to out-of-bounds");
    }
}