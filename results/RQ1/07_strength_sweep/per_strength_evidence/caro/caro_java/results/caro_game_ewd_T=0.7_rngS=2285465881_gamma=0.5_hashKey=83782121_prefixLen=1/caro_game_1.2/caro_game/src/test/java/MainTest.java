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
     * Tests the basic runtime wiring by ensuring the main entry point
     * can be executed without exceptions.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Simply verify that the main method can be called without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * This test ensures that the Rules class correctly identifies valid and invalid moves.
     */
    @Test
    public void testMoveValidityRule() {
        // Create a new Rules instance to test the move validation
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7), "Center move should be valid");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 5), "Move outside left boundary should be invalid");
        assertFalse(rules.isValidMove(15, 5), "Move outside right boundary should be invalid");
        assertFalse(rules.isValidMove(5, -1), "Move outside top boundary should be invalid");
        assertFalse(rules.isValidMove(5, 15), "Move outside bottom boundary should be invalid");
        
        // Test valid move on edge of board
        assertTrue(rules.isValidMove(0, 0), "Top-left corner move should be valid");
        assertTrue(rules.isValidMove(14, 14), "Bottom-right corner move should be valid");
        
        // Test invalid move on already occupied cell
        rules.placeStone(7, 7, "X"); // Place a stone at center
        assertFalse(rules.isValidMove(7, 7), "Move on occupied cell should be invalid");
    }
}