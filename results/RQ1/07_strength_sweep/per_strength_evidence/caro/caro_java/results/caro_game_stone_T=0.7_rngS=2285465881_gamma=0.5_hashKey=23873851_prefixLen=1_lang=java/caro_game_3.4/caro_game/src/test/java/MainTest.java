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
 * Protocol test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the main application can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Simply verify that Main can be instantiated and its main method can be called
        // without throwing exceptions. The actual game logic is tested separately.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the basic functionality of the Rules class with a simple win condition check.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testRulesWinCondition() {
        // Create a new Rules instance with a small board for testing
        Rules rules = new Rules(5);
        
        // Place winning moves for player 'X' horizontally
        rules.placeMove(0, 0, 'X');
        rules.placeMove(0, 1, 'X');
        rules.placeMove(0, 2, 'X');
        rules.placeMove(0, 3, 'X');
        rules.placeMove(0, 4, 'X');
        
        // Verify that player 'X' has won
        assertTrue(rules.checkWinCondition('X'), "Player X should have won with a horizontal line");
        
        // Verify that player 'O' has not won
        assertFalse(rules.checkWinCondition('O'), "Player O should not have won yet");
        
        // Reset board and test vertical win
        Rules rules2 = new Rules(5);
        rules2.placeMove(0, 0, 'O');
        rules2.placeMove(1, 0, 'O');
        rules2.placeMove(2, 0, 'O');
        rules2.placeMove(3, 0, 'O');
        rules2.placeMove(4, 0, 'O');
        
        // Verify that player 'O' has won vertically
        assertTrue(rules2.checkWinCondition('O'), "Player O should have won with a vertical line");
    }
}