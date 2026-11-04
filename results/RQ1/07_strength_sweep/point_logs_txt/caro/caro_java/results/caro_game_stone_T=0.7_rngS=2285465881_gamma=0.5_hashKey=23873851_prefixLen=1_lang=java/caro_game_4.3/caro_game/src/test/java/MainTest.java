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
        // Simply verify that Main can be instantiated and its main method runs
        // without throwing exceptions. The actual game logic is tested separately.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the basic win condition checking functionality.
     * This verifies one small core rule: checking for five consecutive stones.
     */
    @Test
    public void testBasicWinCondition() {
        // Create a game instance to test the rules
        Game game = new Game();
        
        // Verify that the game can be created successfully
        assertNotNull(game);
        
        // Access the rules through the game
        Rules rules = game.getRules();
        assertNotNull(rules);
        
        // Place stones to create a winning condition (five in a row horizontally)
        // This simulates placing X's in positions (0,0) through (0,4)
        rules.placeStone(0, 0, 'X');
        rules.placeStone(0, 1, 'X');
        rules.placeStone(0, 2, 'X');
        rules.placeStone(0, 3, 'X');
        rules.placeStone(0, 4, 'X');
        
        // Verify that the win condition is detected
        assertTrue(rules.checkWinCondition(), "Five consecutive X's should result in a win");
    }
}