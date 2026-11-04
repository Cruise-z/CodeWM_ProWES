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
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test startGame() without side effects,
            // but we can verify the object construction works
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: valid move validation in Rules class.
     * This ensures that the basic game rule checking works correctly.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance to test
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7), 
            "A move in the center of the board should be valid");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(-1, 5), 
            "A move with negative row should be invalid");
        assertFalse(rules.isValidMove(5, 15), 
            "A move with column exceeding board size should be invalid");
        
        // Test valid move at edge of board
        assertTrue(rules.isValidMove(0, 0), 
            "A move at the top-left corner should be valid");
        assertTrue(rules.isValidMove(14, 14), 
            "A move at the bottom-right corner should be valid");
    }
}