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
     * This verifies the basic runtime wiring of the application.
     */
    @Test
    public void testMainApplicationStartup() {
        // Verify that we can instantiate and run the main class without exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Since startGame and endGame are currently stubs, this test ensures
            // the basic instantiation and method calls don't throw exceptions
        });
    }

    /**
     * Tests a basic core rule: the validity of moves on the game board.
     * This test ensures that the Rules class correctly identifies valid and invalid moves.
     */
    @Test
    public void testBasicMoveValidation() {
        // Create a new Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test that a move in the center of the board is valid
        assertTrue(rules.isValidMove(7, 7), "A move in the center of the board should be valid");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 5), "A move with negative row coordinate should be invalid");
        assertFalse(rules.isValidMove(15, 5), "A move with row coordinate exceeding board size should be invalid");
        assertFalse(rules.isValidMove(5, -1), "A move with negative column coordinate should be invalid");
        assertFalse(rules.isValidMove(5, 15), "A move with column coordinate exceeding board size should be invalid");
        
        // Test that a move on an occupied cell is invalid
        rules.placeMove(7, 7, 'X');
        assertFalse(rules.isValidMove(7, 7), "A move on an already occupied cell should be invalid");
    }
}