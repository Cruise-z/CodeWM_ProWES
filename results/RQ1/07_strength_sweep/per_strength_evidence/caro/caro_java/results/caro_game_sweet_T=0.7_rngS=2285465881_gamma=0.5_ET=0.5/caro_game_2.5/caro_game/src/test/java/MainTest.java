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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the game can be started and ended without exceptions.
     */
    @Test
    public void testGameLifecycle() {
        // Arrange
        Main main = new Main();
        
        // Act & Assert - Verify that startGame and endGame can be called without throwing exceptions
        main.game = new Game();
        main.game.startGame();
        main.game.endGame();
    }

    /**
     * Tests one small core rule: validating that a move on an empty board position is valid.
     */
    @Test
    public void testValidMoveOnEmptyPosition() {
        // Arrange
        Rules rules = new Rules();
        
        // Act
        boolean result = rules.isValidMove(7, 7);
        
        // Assert
        assertTrue("A move on an empty board position should be valid", result);
    }

    /**
     * Tests one small core rule: validating that a move on an occupied board position is invalid.
     */
    @Test
    public void testInvalidMoveOnOccupiedPosition() {
        // Arrange
        Rules rules = new Rules();
        
        // Place a stone at position (7, 7) first
        rules.placeStone(7, 7);
        
        // Act
        boolean result = rules.isValidMove(7, 7);
        
        // Assert
        assertFalse("A move on an occupied board position should be invalid", result);
    }

    /**
     * Tests one small core rule: checking win condition after placing 5 stones in a row.
     */
    @Test
    public void testWinConditionHorizontal() {
        // Arrange
        Rules rules = new Rules();
        
        // Place 5 stones horizontally
        for (int i = 0; i < 5; i++) {
            rules.placeStone(7, 7 + i);
        }
        
        // Act
        boolean result = rules.checkWinCondition(7, 11);
        
        // Assert
        assertTrue("Five consecutive stones in a row should constitute a win", result);
    }
}