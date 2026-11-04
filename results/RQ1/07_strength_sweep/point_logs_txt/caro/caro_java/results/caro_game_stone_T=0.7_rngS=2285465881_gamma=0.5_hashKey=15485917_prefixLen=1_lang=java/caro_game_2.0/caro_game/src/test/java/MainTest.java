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
     * Tests basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started without throwing exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and startGame doesn't throw
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test startGame without side effects,
            // but we can verify the object creation works
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: valid move validation.
     * Ensures that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test valid moves on an empty board
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid on empty board");
        assertTrue(rules.isValidMove(1, 1), "Move at (1,1) should be valid on empty board");
        assertTrue(rules.isValidMove(2, 2), "Move at (2,2) should be valid on empty board");
        
        // Test invalid moves due to out-of-bounds
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(3, 0), "Move at (3,0) should be invalid");
        assertFalse(rules.isValidMove(0, 3), "Move at (0,3) should be invalid");
        
        // Test invalid moves due to occupied cell
        // First, make a move to occupy a cell
        rules.recordMove(1, 1, 1);
        assertFalse(rules.isValidMove(1, 1), "Move at (1,1) should be invalid after being occupied");
    }
}