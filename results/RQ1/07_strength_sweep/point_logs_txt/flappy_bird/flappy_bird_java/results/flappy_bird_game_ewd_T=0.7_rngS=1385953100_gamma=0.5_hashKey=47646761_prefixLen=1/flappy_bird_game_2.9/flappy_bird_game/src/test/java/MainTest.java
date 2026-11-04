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
     * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
     * This verifies that all core components are properly connected.
     */
    @Test
    public void testGameInitializationAndBasicFlow() {
        // Create a new game instance - this tests the basic runtime wiring
        Game game = new Game();
        
        // Verify initial state
        assertNotNull(game, "Game should be successfully created");
        assertTrue(game.isRunning(), "Game should start in running state");
        assertEquals(0, game.getScore(), "Initial score should be zero");
        
        // Test bird initialization
        Bird bird = new Bird(200.0);
        assertNotNull(bird, "Bird should be successfully created");
        assertEquals(200.0, bird.getY(), "Bird should start at correct Y position");
        assertEquals(0.0, bird.getVelocity(), "Bird should start with zero velocity");
        
        // Test pipe initialization
        Pipe pipe = new Pipe(400.0);
        assertNotNull(pipe, "Pipe should be successfully created");
        assertEquals(400.0, pipe.getX(), "Pipe should start at correct X position");
        assertTrue(pipe.getTopPipeHeight() > 0, "Top pipe height should be positive");
        assertTrue(pipe.getBottomPipeHeight() > 0, "Bottom pipe height should be positive");
        
        // Test collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        assertNotNull(collisionDetector, "Collision detector should be successfully created");
        
        // Test score board
        ScoreBoard scoreBoard = new ScoreBoard();
        assertNotNull(scoreBoard, "Score board should be successfully created");
        assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
        
        // Test basic game flow
        game.flap(); // Make bird flap
        assertEquals(-8.0, bird.getVelocity(), "Bird velocity should be set correctly after flap");
        
        // Move game once
        game.startGame();
        
        // Verify game state after one iteration
        assertTrue(game.isRunning(), "Game should still be running after one iteration");
        assertEquals(0, game.getScore(), "Score should remain zero after one iteration");
    }
    
    /**
     * Tests one small core rule: pipe generation produces valid pipe heights.
     */
    @Test
    public void testPipeGenerationValidHeights() {
        Pipe pipe = new Pipe(400.0);
        
        // Generate multiple pipes to ensure consistent behavior
        for (int i = 0; i < 10; i++) {
            pipe.generate();
            
            double topHeight = pipe.getTopPipeHeight();
            double bottomHeight = pipe.getBottomPipeHeight();
            
            // Verify both heights are within valid range
            assertTrue(topHeight >= 50 && topHeight <= 300, 
                      "Top pipe height should be between 50 and 300");
            assertTrue(bottomHeight >= 50 && bottomHeight <= 300, 
                      "Bottom pipe height should be between 50 and 300");
            
            // Verify the gap is maintained
            double totalHeight = topHeight + bottomHeight;
            assertEquals(400 - 150, totalHeight, 0.001, 
                        "Sum of pipe heights should equal screen height minus gap");
        }
    }
}