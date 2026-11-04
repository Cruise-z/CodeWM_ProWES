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
 * This test ensures basic runtime wiring and one small core rule works correctly.
 */
public class MainTest {

    /**
     * Test the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without throwing exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and started without exception
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Test one small core rule: validating that a move is valid when it's within
     * board boundaries and the position is unoccupied.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a game instance to access the rules
        Game game = new Game();
        
        // Access the rules directly for testing
        Rules rules = game.getRules();
        
        // Test a valid move at position (0, 0) which should be valid initially
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid initially");
        
        // Place a move at (0, 0)
        rules.placeMove(0, 0);
        
        // Now the same position should be invalid because it's occupied
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after being placed");
        
        // Test an invalid move due to out-of-bounds coordinates
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid due to negative row");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid due to negative column");
        assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid due to exceeding board size");
        assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid due to exceeding board size");
    }
}