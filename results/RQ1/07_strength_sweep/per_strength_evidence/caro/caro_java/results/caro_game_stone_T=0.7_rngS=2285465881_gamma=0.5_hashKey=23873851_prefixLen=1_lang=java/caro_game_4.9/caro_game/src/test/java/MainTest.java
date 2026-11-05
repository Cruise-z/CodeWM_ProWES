/*
 * Copyright 2023 Caro Game Project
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
        // Simply verify that Main can be instantiated and its main method runs
        // without throwing exceptions. The actual game logic is tested separately.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the basic win condition checking functionality.
     * This verifies one small core rule: checking for a win condition on a board.
     */
    @Test
    public void testBasicWinCondition() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Place 5 'X' stones in a horizontal line to trigger a win
        rules.placeStone(0, 0, 'X');
        rules.placeStone(0, 1, 'X');
        rules.placeStone(0, 2, 'X');
        rules.placeStone(0, 3, 'X');
        rules.placeStone(0, 4, 'X');
        
        // Verify that the win condition is detected
        assertTrue(rules.checkWinCondition(), "Five consecutive X stones should result in a win");
    }
}