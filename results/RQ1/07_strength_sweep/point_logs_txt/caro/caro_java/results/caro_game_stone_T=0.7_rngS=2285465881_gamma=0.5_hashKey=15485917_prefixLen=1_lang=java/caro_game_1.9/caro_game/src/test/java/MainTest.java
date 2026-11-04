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
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main entry point can be invoked without exceptions.
     * This validates basic runtime wiring.
     */
    @Test
    public void testMainEntryPoint() {
        // This test ensures that the main method can be called without throwing exceptions
        // It doesn't test functionality beyond the fact that the program starts
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests a simple core rule: valid move validation.
     * This validates that the rules engine correctly identifies valid moves.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Test valid moves within bounds
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(1, 1), "Move at (1,1) should be valid");
        assertTrue(rules.isValidMove(2, 2), "Move at (2,2) should be valid");
        
        // Test invalid moves outside bounds
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(3, 0), "Move at (3,0) should be invalid");
        assertFalse(rules.isValidMove(0, 3), "Move at (0,3) should be invalid");
        
        // Test invalid moves on occupied positions
        // Place a move first
        rules.placeMove(0, 0, 1);
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after being occupied");
    }
}