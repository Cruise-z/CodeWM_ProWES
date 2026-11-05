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
        
        // Verify that game can be started and ended without exception
        assertDoesNotThrow(() -> {
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests a basic rule: valid moves should be accepted.
     * This verifies one small core rule.
     */
    @Test
    public void testValidMove() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0,0) is valid
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        
        // Test that a move at position (18,18) is valid  
        assertTrue(rules.isValidMove(18, 18), "Move at (18,18) should be valid");
        
        // Test that a move outside board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(19, 0), "Move at (19,0) should be invalid");
        assertFalse(rules.isValidMove(0, 19), "Move at (0,19) should be invalid");
    }
}