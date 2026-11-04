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
 * Test class for the Caro game's runtime wiring and basic core rule.
 * This test ensures the basic runtime setup works and validates one core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Create Main instance and verify it can be created
        Main main = new Main();
        assertNotNull(main);
        
        // Verify game instance is properly initialized
        assertNotNull(main.game);
    }

    /**
     * Tests one small core rule: checking that a valid move is correctly validated.
     * This test verifies the Rules.isValidMove method works for a valid move.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (7, 7) which should be valid
        assertTrue(rules.isValidMove(7, 7), 
            "A move at position (7, 7) should be valid since it's within bounds and unoccupied");
    }

    /**
     * Tests one small core rule: checking that an invalid move is correctly rejected.
     * This test verifies the Rules.isValidMove method rejects moves outside the board.
     */
    @Test
    public void testInvalidMoveValidation() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test an invalid move at position (15, 15) which is outside the board
        assertFalse(rules.isValidMove(15, 15), 
            "A move at position (15, 15) should be invalid since it's outside the board boundaries");
    }
}