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

package com.flappybird;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be initialized and started without exceptions.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game initializes correctly
        assertNotNull(game);
        assertNotNull(game.getBird());
        assertNotNull(game.getPipe());
        assertNotNull(game.getScoreBoard());
        
        // Verify initial state
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
    }

    /**
     * Tests the core rule of updating score when bird passes a pipe.
     * This verifies one small core rule.
     */
    @Test
    public void testScoreUpdateWhenBirdPassesPipe() {
        // Create a new game instance
        Game game = new Game();
        
        // Initially, score should be 0
        assertEquals(0, game.getScore());
        
        // Simulate bird passing the pipe by manipulating the pipe's state
        Pipe pipe = game.getPipe();
        pipe.markAsPassed();
        
        // Manually trigger score update (normally done in startGame)
        game.getScoreBoard().updateScore();
        
        // Verify score is updated
        assertEquals(1, game.getScore());
    }
}