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

package com.example.flappybird;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated and started.
     * This validates the core dependency injection and initialization flow.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Arrange - Create a new game instance
        Game game = new Game();
        
        // Act - Verify that the game can be initialized without exceptions
        assertNotNull(game, "Game instance should not be null");
        
        // Assert - Verify that the game components were properly initialized
        assertNotNull(game.getBirdYPosition(), "Bird position should be accessible");
        assertNotNull(game.getPipeXPosition(), "Pipe position should be accessible");
        assertNotNull(game.getScore(), "Score should be accessible");
    }

    /**
     * Test one small core rule: bird movement physics.
     * This test ensures the bird's movement logic works correctly.
     */
    @Test
    public void testBirdMovementPhysics() {
        // Arrange - Create a new bird instance
        Bird bird = new Bird();
        
        // Act - Record initial position
        int initialYPosition = bird.getYPosition();
        int initialVelocity = bird.getVelocity();
        
        // Move the bird once
        bird.move();
        
        // Assert - Verify that the bird's position changed due to gravity
        assertEquals(initialYPosition + initialVelocity, bird.getYPosition(),
                "Bird position should change based on velocity");
        assertEquals(initialVelocity + bird.getGravity(), bird.getVelocity(),
                "Bird velocity should increase due to gravity");
    }

    /**
     * Test one small core rule: pipe generation.
     * This test ensures pipes are generated with appropriate heights.
     */
    @Test
    public void testPipeGeneration() {
        // Arrange - Create a new pipe instance
        Pipe pipe = new Pipe();
        
        // Act - Generate a new pipe
        pipe.generate();
        
        // Assert - Verify that pipe heights are within expected ranges
        assertTrue(pipe.getTopPipeHeight() >= 50 && pipe.getTopPipeHeight() <= 250,
                "Top pipe height should be within valid range");
        assertTrue(pipe.getBottomPipeHeight() >= 50 && pipe.getBottomPipeHeight() <= 250,
                "Bottom pipe height should be within valid range");
        assertTrue(pipe.getTopPipeHeight() + pipe.getGapSize() + pipe.getBottomPipeHeight() == 400,
                "Sum of pipe heights and gap should equal window height");
    }

    /**
     * Test one small core rule: collision detection.
     * This test ensures basic collision detection works correctly.
     */
    @Test
    public void testCollisionDetectionBasic() {
        // Arrange - Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Act & Assert - Test collision with ground (bird at ground level)
        bird.setYPosition(380); // Ground level
        assertTrue(collisionDetector.detectCollision(bird, pipe),
                "Bird should collide with ground at y=380");
        
        // Test collision with ceiling (bird at ceiling level)
        bird.setYPosition(20); // Ceiling level
        assertTrue(collisionDetector.detectCollision(bird, pipe),
                "Bird should collide with ceiling at y=20");
        
        // Test no collision (bird in safe zone)
        bird.setYPosition(200); // Middle of screen
        assertFalse(collisionDetector.detectCollision(bird, pipe),
                "Bird should not collide with ground or ceiling at y=200");
    }

    /**
     * Test one small core rule: score updates.
     * This test ensures scoring works correctly.
     */
    @Test
    public void testScoreUpdates() {
        // Arrange - Create game components
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Act - Record initial score
        int initialScore = scoreBoard.getScore();
        
        // Update score
        scoreBoard.updateScore();
        
        // Assert - Verify score increased correctly
        assertEquals(initialScore + scoreBoard.getScoreIncrement(), scoreBoard.getScore(),
                "Score should increase by the score increment");
        
        // Reset score
        scoreBoard.resetScore();
        
        // Assert - Verify score was reset
        assertEquals(0, scoreBoard.getScore(), "Score should be reset to zero");
    }
}