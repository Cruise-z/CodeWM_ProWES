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
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main entry point can be called
     * and the game initializes correctly without throwing exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Simply verify that the main method can be invoked without exception
        // This test ensures the basic runtime setup works
        Main.main(new String[]{});
    }

    /**
     * Tests a small core rule: validating that a move in an empty cell is valid.
     * This test directly exercises the Rules.isValidMove() method.
     */
    @Test
    public void testValidMoveOnEmptyCell() {
        Rules rules = new Rules();
        
        // Test that a move at position (7,7) is valid when the cell is empty
        boolean result = rules.isValidMove(7, 7);
        assertTrue("Move at empty cell (7,7) should be valid", result);
    }

    /**
     * Tests a small core rule: validating that a move outside the board boundaries is invalid.
     * This test directly exercises the Rules.isValidMove() method.
     */
    @Test
    public void testInvalidMoveOutsideBoard() {
        Rules rules = new Rules();
        
        // Test that a move outside the board is invalid
        boolean result = rules.isValidMove(-1, 5);
        assertFalse("Move outside board should be invalid", result);
        
        result = rules.isValidMove(15, 5);
        assertFalse("Move outside board should be invalid", result);
        
        result = rules.isValidMove(5, -1);
        assertFalse("Move outside board should be invalid", result);
        
        result = rules.isValidMove(5, 15);
        assertFalse("Move outside board should be invalid", result);
    }

    /**
     * Tests a small core rule: validating that a move on an occupied cell is invalid.
     * This test directly exercises the Rules.isValidMove() method.
     */
    @Test
    public void testInvalidMoveOnOccupiedCell() {
        Rules rules = new Rules();
        
        // Place a stone at (7,7)
        rules.placeStone(7, 7);
        
        // Test that a move at the same position is now invalid
        boolean result = rules.isValidMove(7, 7);
        assertFalse("Move on occupied cell should be invalid", result);
    }
}