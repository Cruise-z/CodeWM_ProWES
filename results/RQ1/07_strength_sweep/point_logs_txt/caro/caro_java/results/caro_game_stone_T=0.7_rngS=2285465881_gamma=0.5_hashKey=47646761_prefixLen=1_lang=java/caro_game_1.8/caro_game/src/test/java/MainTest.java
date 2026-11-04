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
     * Tests that the main entry point can be invoked without exception.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainEntryPoint() {
        // Simply invoke the main method to ensure no exceptions occur
        // The actual game logic is tested separately
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    /**
     * Tests the basic win condition checking functionality.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testWinConditionBasic() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Make a move at position (7, 7) for player 1
        rules.makeMove(7, 7, 1);
        
        // Check that the win condition is not met yet (only one piece)
        assertFalse(rules.checkWinCondition(7, 7, 1));
        
        // Make four more moves in a horizontal line for player 1
        rules.makeMove(7, 8, 1);
        rules.makeMove(7, 9, 1);
        rules.makeMove(7, 10, 1);
        rules.makeMove(7, 11, 1);
        
        // Verify that player 1 now has a winning condition
        assertTrue(rules.checkWinCondition(7, 11, 1));
    }
}