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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that we can create Main instance and call its methods
        Main main = new Main();
        // Since startGame and endGame just print messages, we're mainly
        // verifying no exceptions occur during the process
        main.game = new Game();
        main.game.startGame();
        main.game.endGame();
    }

    /**
     * Tests one small core rule: validating that a move in a valid position
     * is correctly identified as valid.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a new rules instance to test
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0) which should be valid
        boolean isValid = rules.isValidMove(0, 0);
        assertTrue("Move at (0, 0) should be valid", isValid);
        
        // Test that placing a symbol at (0, 0) works
        rules.placeSymbol(0, 0, 'X');
        
        // Now the same move should be invalid since it's occupied
        isValid = rules.isValidMove(0, 0);
        assertTrue("Move at (0, 0) should be invalid after placing a symbol", !isValid);
    }
}