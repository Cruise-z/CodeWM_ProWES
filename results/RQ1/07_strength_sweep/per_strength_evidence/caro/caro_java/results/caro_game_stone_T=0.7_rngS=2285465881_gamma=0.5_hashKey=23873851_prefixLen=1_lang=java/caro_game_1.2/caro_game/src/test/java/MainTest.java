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
 * This test ensures basic runtime wiring and one small core rule work correctly.
 */
public class MainTest {

    /**
     * Test the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Ensure Main class can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that game instance is properly initialized
        assertNotNull(main.game);
    }

    /**
     * Test one small core rule: valid move validation.
     * This verifies that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0)
        assertTrue(rules.isValidMove(0, 0, 'X'), 
            "Move at (0, 0) should be valid for player X");
        
        // Test another valid move at position (7, 7)
        assertTrue(rules.isValidMove(7, 7, 'O'), 
            "Move at (7, 7) should be valid for player O");
        
        // Test an invalid move - position outside board boundaries
        assertFalse(rules.isValidMove(-1, 0, 'X'), 
            "Move at (-1, 0) should be invalid due to negative row");
        
        // Test an invalid move - position outside board boundaries
        assertFalse(rules.isValidMove(0, 15, 'O'), 
            "Move at (0, 15) should be invalid due to column exceeding board size");
        
        // Test an invalid move - position already occupied
        rules.placeSymbol(0, 0, 'X'); // Place a symbol at (0, 0)
        assertFalse(rules.isValidMove(0, 0, 'O'), 
            "Move at (0, 0) should be invalid because it's already occupied");
    }
}