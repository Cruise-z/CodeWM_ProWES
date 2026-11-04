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
     * Tests basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without throwing exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and run without exception
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: move validation.
     * Ensures that the Rules class correctly validates moves.
     */
    @Test
    public void testMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test valid move in bounds
        assertTrue(rules.isValidMove(0, 0), "Valid move at (0,0) should be accepted");
        
        // Test invalid move outside bounds
        assertFalse(rules.isValidMove(-1, 0), "Invalid move at (-1,0) should be rejected");
        assertFalse(rules.isValidMove(0, -1), "Invalid move at (0,-1) should be rejected");
        assertFalse(rules.isValidMove(20, 0), "Invalid move at (20,0) should be rejected");
        assertFalse(rules.isValidMove(0, 20), "Invalid move at (0,20) should be rejected");
        
        // Test valid move on occupied cell
        rules.makeMoveOnBoard(0, 0, 'X');
        assertFalse(rules.isValidMove(0, 0), "Occupied cell (0,0) should be rejected");
    }
}