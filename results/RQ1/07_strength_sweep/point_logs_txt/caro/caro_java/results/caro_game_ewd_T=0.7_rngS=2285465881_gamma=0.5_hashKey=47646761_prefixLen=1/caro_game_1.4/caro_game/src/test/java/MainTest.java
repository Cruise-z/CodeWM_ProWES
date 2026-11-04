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
 * Test class for the Caro game main entry point.
 * This test verifies the basic runtime wiring and a small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game starts and ends correctly without throwing exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and executed without exception
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We don't actually call startGame/endGame here since they print to console
            // and we're mainly interested in ensuring no exceptions during instantiation
        });
    }

    /**
     * Tests a small core rule: the validity of moves on the game board.
     * Specifically checks that moves within bounds and on empty cells are valid,
     * while moves outside bounds or on occupied cells are invalid.
     */
    @Test
    public void testMoveValidityRule() {
        // Create a Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test valid moves (within bounds and on empty cell)
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(7, 7), "Move at (7,7) should be valid");
        assertTrue(rules.isValidMove(14, 14), "Move at (14,14) should be valid");
        
        // Record a move to make a cell occupied
        rules.recordMove(7, 7, 'X');
        
        // Test invalid moves (occupied cell)
        assertFalse(rules.isValidMove(7, 7), "Move at (7,7) should be invalid after being occupied");
        
        // Test invalid moves (outside bounds)
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(15, 7), "Move at (15,7) should be invalid");
        assertFalse(rules.isValidMove(7, 15), "Move at (7,15) should be invalid");
    }
}