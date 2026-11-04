/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.caro.game;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main entry point can be executed without exceptions.
     * This verifies the basic runtime wiring of the application.
     */
    @Test
    public void testMainEntryExecution() {
        // Simply ensure that main method executes without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the basic functionality of the Rules class with a simple win condition check.
     * This verifies one small core rule of the game.
     */
    @Test
    public void testWinConditionBasic() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Make a series of moves that should result in a win
        // Place 5 X's in a horizontal line
        rules.makeMove(7, 7, 'X');
        rules.makeMove(7, 6, 'X');
        rules.makeMove(7, 5, 'X');
        rules.makeMove(7, 4, 'X');
        rules.makeMove(7, 3, 'X');
        
        // Check if Player X has won
        boolean playerXWin = rules.checkWinCondition(7, 3, 'X');
        assertTrue(playerXWin, "Player X should have won with 5 consecutive pieces");
        
        // Verify that Player O hasn't won
        boolean playerOWin = rules.checkWinCondition(7, 3, 'O');
        assertFalse(playerOWin, "Player O should not have won");
    }
}