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
    public void testMainEntryCanBeInvoked() {
        // Simply invoke the main method - if it doesn't throw an exception,
        // we consider this test passed
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the basic functionality of the Rules class for a simple win condition.
     * This verifies one small core rule.
     */
    @Test
    public void testSimpleWinCondition() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Make a move for player 1 at position (0, 0)
        rules.makeMove(0, 0, 1);
        
        // Make another move for player 1 at position (0, 1)
        rules.makeMove(0, 1, 1);
        
        // Make another move for player 1 at position (0, 2)
        rules.makeMove(0, 2, 1);
        
        // Make another move for player 1 at position (0, 3)
        rules.makeMove(0, 3, 1);
        
        // Make another move for player 1 at position (0, 4)
        rules.makeMove(0, 4, 1);
        
        // Verify that player 1 wins with five consecutive marks in a row
        assertTrue(rules.checkWinCondition(0, 4, 1));
    }
}