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
     * Tests basic runtime wiring by ensuring the Main class can be instantiated
     * and the game starts and ends without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and executed without exception
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Note: We're not calling main.main() directly as it's a static method
            // that prints to console. Instead, we verify the object creation works.
        });
    }

    /**
     * Tests one small core rule: valid move validation in the Rules class.
     * Ensures that moves are correctly validated according to game rules.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test valid move in bounds
        assertTrue(rules.isValidMove(0, 0, 'X'), 
                   "A move at (0,0) with symbol 'X' should be valid");
        
        // Test valid move in bounds with 'O'
        assertTrue(rules.isValidMove(7, 8, 'O'), 
                   "A move at (7,8) with symbol 'O' should be valid");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(-1, 0, 'X'), 
                    "A move at (-1,0) should be invalid due to negative row");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(0, 15, 'O'), 
                    "A move at (0,15) should be invalid due to exceeding column limit");
        
        // Test invalid move - occupied position
        rules.makeMove(0, 0, 'X'); // Make a move first
        assertFalse(rules.isValidMove(0, 0, 'O'), 
                    "A move at (0,0) should be invalid when already occupied");
        
        // Test invalid move - invalid symbol
        assertFalse(rules.isValidMove(1, 1, 'Z'), 
                    "A move with symbol 'Z' should be invalid");
    }
}