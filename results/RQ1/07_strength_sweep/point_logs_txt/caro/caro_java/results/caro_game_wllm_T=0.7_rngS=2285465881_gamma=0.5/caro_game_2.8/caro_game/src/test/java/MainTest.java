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
        // Simply test that main can be called without throwing exceptions
        // This validates the basic runtime wiring
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main application should initialize and run without exceptions: " + e.getMessage());
        }
    }

    /**
     * Tests the core rule: isValidMove returns false for invalid positions.
     * This validates one small core rule.
     */
    @Test
    public void testIsValidMoveInvalidPosition() {
        Rules rules = new Rules();
        
        // Test coordinates outside the board boundaries
        assertFalse("Move at (-1, 0) should be invalid", rules.isValidMove(-1, 0));
        assertFalse("Move at (0, -1) should be invalid", rules.isValidMove(0, -1));
        assertFalse("Move at (15, 0) should be invalid", rules.isValidMove(15, 0));
        assertFalse("Move at (0, 15) should be invalid", rules.isValidMove(0, 15));
        
        // Test coordinates within boundaries but occupied (should be handled by game logic)
        // We'll test that the initial board is empty
        assertTrue("Move at (0, 0) should be valid on empty board", rules.isValidMove(0, 0));
        assertTrue("Move at (7, 7) should be valid on empty board", rules.isValidMove(7, 7));
    }
}