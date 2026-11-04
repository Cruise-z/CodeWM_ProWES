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
     * Tests that the main entry point can be invoked without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainEntryPoint() {
        // This test ensures the main method can be called without throwing exceptions
        // It's a basic smoke test for the runtime setup
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests a basic core rule: move validation.
     * This verifies that the rules engine correctly identifies valid moves.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Test that an empty board position is valid
        assertTrue(rules.isValidMove(7, 7), "Position (7,7) should be valid on an empty board");
        
        // Test that a position outside the board is invalid
        assertFalse(rules.isValidMove(-1, 5), "Position (-1,5) should be invalid");
        assertFalse(rules.isValidMove(15, 5), "Position (15,5) should be invalid");
        assertFalse(rules.isValidMove(5, -1), "Position (5,-1) should be invalid");
        assertFalse(rules.isValidMove(5, 15), "Position (5,15) should be invalid");
        
        // Test that an occupied position is invalid
        rules.placeMove(1, 7, 7); // Place a move
        assertFalse(rules.isValidMove(7, 7), "Position (7,7) should be invalid after being occupied");
    }
}