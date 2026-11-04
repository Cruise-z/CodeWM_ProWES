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
     * Test that the main application can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainApplicationStartup() {
        // Simply verify that the Main class can be instantiated and its main method runs
        // without throwing exceptions. The actual game logic is tested separately.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the basic functionality of the Rules class for validating moves.
     * This verifies one small core rule.
     */
    @Test
    public void testRulesValidateMove() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test valid move at position (7, 7)
        assertTrue(rules.isValidMove(7, 7, 1), 
            "Valid move at center of board should be accepted");
        
        // Test invalid move - position outside board boundaries
        assertFalse(rules.isValidMove(-1, 5, 1),
            "Move with negative row should be rejected");
        assertFalse(rules.isValidMove(15, 5, 1),
            "Move beyond board height should be rejected");
        assertFalse(rules.isValidMove(5, -1, 1),
            "Move with negative column should be rejected");
        assertFalse(rules.isValidMove(5, 15, 1),
            "Move beyond board width should be rejected");
        
        // Test invalid move - position already occupied
        rules.updateBoard(7, 7, 1); // Occupy the position
        assertFalse(rules.isValidMove(7, 7, 2),
            "Move on occupied position should be rejected");
        
        // Test invalid move - invalid player number
        assertFalse(rules.isValidMove(5, 5, 3),
            "Move with invalid player number should be rejected");
        assertFalse(rules.isValidMove(5, 5, 0),
            "Move with invalid player number should be rejected");
    }
}