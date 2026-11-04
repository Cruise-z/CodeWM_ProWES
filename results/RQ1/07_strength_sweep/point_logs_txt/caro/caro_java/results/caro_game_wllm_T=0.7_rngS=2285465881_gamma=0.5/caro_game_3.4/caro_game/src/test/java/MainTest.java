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

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main application can be initialized and run without exceptions.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testMainApplicationInitialization() {
        // Simply test that the main method can be called without throwing exceptions
        // The actual game logic is tested in other components
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main application should start without exceptions: " + e.getMessage());
        }
    }

    /**
     * Tests a basic core rule: move validation.
     * This ensures the rules engine correctly identifies valid moves.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test a valid move in the center of the board
        assertTrue("Move at center should be valid",
                rules.isValidMove(7, 7, 'X'));
        
        // Test an invalid move - coordinates outside the board
        assertFalse("Move outside board should be invalid",
                rules.isValidMove(-1, 5, 'X'));
        assertFalse("Move outside board should be invalid",
                rules.isValidMove(15, 5, 'X'));
        assertFalse("Move outside board should be invalid",
                rules.isValidMove(5, -1, 'X'));
        assertFalse("Move outside board should be invalid",
                rules.isValidMove(5, 15, 'X'));
        
        // Test an invalid move - position already occupied
        rules.placeMove(7, 7, 'O');
        assertFalse("Move on occupied cell should be invalid",
                rules.isValidMove(7, 7, 'X'));
    }
}