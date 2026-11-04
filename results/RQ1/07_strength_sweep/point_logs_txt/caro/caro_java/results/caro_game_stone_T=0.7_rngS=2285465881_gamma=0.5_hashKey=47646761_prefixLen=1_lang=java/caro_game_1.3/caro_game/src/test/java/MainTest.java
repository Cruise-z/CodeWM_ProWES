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
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies the basic runtime wiring and a small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game starts and ends correctly without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests a small core rule: the validity of moves on the game board.
     * Specifically checks that moves within bounds and on empty cells are valid,
     * while moves outside bounds or on occupied cells are invalid.
     */
    @Test
    public void testCoreRuleMoveValidation() {
        // Create a new Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test valid move on an empty cell
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid on an empty board");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid");
        
        // Test invalid move on an occupied cell
        rules.recordMove(0, 0, 'X');
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after being occupied");
    }
}