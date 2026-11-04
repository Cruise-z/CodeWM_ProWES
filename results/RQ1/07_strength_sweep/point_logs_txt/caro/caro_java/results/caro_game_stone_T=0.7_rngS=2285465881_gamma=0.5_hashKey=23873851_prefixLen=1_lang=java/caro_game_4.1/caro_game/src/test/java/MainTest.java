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
     * Test that the main application can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Simply verify that the main class can be instantiated and its main method can be called
        // without throwing any exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the basic functionality of the Rules class to ensure core game logic works.
     * Specifically tests that a valid move is correctly identified.
     */
    @Test
    public void testRulesValidMove() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0)
        assertTrue(rules.isValidMove(0, 0), "A move at (0, 0) should be valid on an empty board");
        
        // Test an invalid move at position (-1, 0) which is out of bounds
        assertFalse(rules.isValidMove(-1, 0), "A move at (-1, 0) should be invalid due to out of bounds");
        
        // Test an invalid move at position (15, 15) which is out of bounds
        assertFalse(rules.isValidMove(15, 15), "A move at (15, 15) should be invalid due to out of bounds");
        
        // Test an invalid move at a position that is already occupied
        // We'll first make a move to occupy a cell
        rules.updateBoard(5, 5, 'X');
        assertFalse(rules.isValidMove(5, 5), "A move at (5, 5) should be invalid since it's already occupied");
    }
}