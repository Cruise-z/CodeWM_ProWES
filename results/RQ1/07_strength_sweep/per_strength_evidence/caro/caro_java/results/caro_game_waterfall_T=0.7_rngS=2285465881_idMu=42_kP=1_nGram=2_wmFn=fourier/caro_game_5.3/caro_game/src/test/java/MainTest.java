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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main class can be instantiated and the game can be started and ended.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameLifecycle() {
        // Create an instance of the main class
        Main main = new Main();
        
        // Verify that game field is properly initialized
        assertNotNull(main.game, "Game should be initialized in main");
        
        // Start the game - should not throw any exceptions
        assertDoesNotThrow(() -> {
            main.game.startGame();
        }, "startGame() should not throw exceptions");
        
        // End the game - should not throw any exceptions
        assertDoesNotThrow(() -> {
            main.game.endGame();
        }, "endGame() should not throw exceptions");
    }

    /**
     * Tests one small core rule: isValidMove returns correct values.
     * This verifies core rule functionality.
     */
    @Test
    public void testIsValidMove() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7), "Valid move in center should return true");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 7), "Move outside left boundary should return false");
        assertFalse(rules.isValidMove(15, 7), "Move outside right boundary should return false");
        assertFalse(rules.isValidMove(7, -1), "Move outside top boundary should return false");
        assertFalse(rules.isValidMove(7, 15), "Move outside bottom boundary should return false");
        
        // Test invalid move on occupied cell
        rules.placeMove(7, 7, 'X');
        assertFalse(rules.isValidMove(7, 7), "Move on occupied cell should return false");
    }
}