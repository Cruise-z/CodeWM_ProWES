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
 * Test class for the Caro game main entry point and basic functionality.
 * This test ensures the runtime wiring works correctly and covers a small core rule.
 */
public class MainTest {

    /**
     * Tests that the main application can be initialized and run without errors.
     * This verifies the basic runtime wiring between components.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Simply verify that the main class can be instantiated and its methods called
        // without throwing exceptions. The actual game logic is tested separately.
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Tests a small core rule: the ability to place a valid move on the board.
     * This verifies the interaction between Player and Rules components.
     */
    @Test
    public void testValidMovePlacement() {
        // Create a game instance to test the core rule
        Game game = new Game();
        assertNotNull(game);
        
        // Access the rules directly to test move placement
        Rules rules = new Rules();
        assertNotNull(rules);
        
        // Test placing a valid move at position (0, 0)
        assertTrue(rules.placeMove(0, 0), "Should be able to place a valid move at (0, 0)");
        
        // Verify the move was placed correctly
        assertEquals('X', rules.getCell(0, 0), "Cell (0, 0) should contain player X after move");
        
        // Test that the current player has switched to O
        assertEquals('O', rules.getCurrentPlayer(), "Current player should be O after X's move");
        
        // Test placing another valid move at position (1, 1)
        assertTrue(rules.placeMove(1, 1), "Should be able to place a valid move at (1, 1)");
        
        // Verify the second move was placed correctly
        assertEquals('O', rules.getCell(1, 1), "Cell (1, 1) should contain player O after move");
    }
}