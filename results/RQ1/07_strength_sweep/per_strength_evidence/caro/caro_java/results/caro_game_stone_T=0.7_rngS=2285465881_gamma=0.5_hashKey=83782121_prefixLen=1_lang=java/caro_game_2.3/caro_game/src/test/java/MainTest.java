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
     * Tests that the main application can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainApplicationStartup() {
        // Just ensure the main method can be called without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests a basic core rule: valid move validation.
     * This verifies the Rules class functionality.
     */
    @Test
    public void testValidMoveValidation() {
        Rules rules = new Rules();
        
        // Test that a move in the center of the board is valid
        assertTrue(rules.isValidMove(7, 7), "Center position should be valid");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 5), "Negative row should be invalid");
        assertFalse(rules.isValidMove(15, 5), "Row beyond board should be invalid");
        assertFalse(rules.isValidMove(5, -1), "Negative column should be invalid");
        assertFalse(rules.isValidMove(5, 15), "Column beyond board should be invalid");
        
        // Test that placing a move makes the position occupied
        assertTrue(rules.placeMove(7, 7), "First move should succeed");
        assertFalse(rules.isValidMove(7, 7), "Occupied position should be invalid");
    }
}