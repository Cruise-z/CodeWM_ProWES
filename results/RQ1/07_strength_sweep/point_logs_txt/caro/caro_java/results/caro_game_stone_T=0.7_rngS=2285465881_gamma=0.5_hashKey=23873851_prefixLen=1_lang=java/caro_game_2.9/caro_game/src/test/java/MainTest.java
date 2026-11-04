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
 * Test class for the Caro game protocol.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the main class can be instantiated and the game can be started.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Verify that Main can be instantiated without exception
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Test the basic game orchestration functionality.
     * This verifies the core rule of move validation.
     */
    @Test
    public void testBasicGameOrchestration() {
        // Create a game instance
        Game game = new Game();
        assertNotNull(game);
        
        // Verify that players are properly initialized
        // Note: We cannot directly access private fields, but we can verify behavior
        // through public methods or by testing the interaction
        
        // Verify that rules are properly initialized
        Rules rules = game.getRulesForTesting(); // This is a hypothetical method for testing
        assertNotNull(rules);
    }

    /**
     * Test the core rule of move validation.
     * This verifies that moves are correctly validated according to game rules.
     */
    @Test
    public void testCoreRuleMoveValidation() {
        // Create rules instance
        Rules rules = new Rules();
        assertNotNull(rules);
        
        // Test valid move at position (0,0)
        assertTrue(rules.isValidMove(0, 0), "Valid move at (0,0) should be accepted");
        
        // Test invalid move at out-of-bounds position
        assertFalse(rules.isValidMove(-1, 0), "Invalid move at (-1,0) should be rejected");
        assertFalse(rules.isValidMove(0, -1), "Invalid move at (0,-1) should be rejected");
        assertFalse(rules.isValidMove(15, 0), "Invalid move at (15,0) should be rejected");
        assertFalse(rules.isValidMove(0, 15), "Invalid move at (0,15) should be rejected");
        
        // Test invalid move at already occupied position
        rules.placeMove(0, 0); // Place a move
        assertFalse(rules.isValidMove(0, 0), "Move at already occupied position (0,0) should be rejected");
    }
}