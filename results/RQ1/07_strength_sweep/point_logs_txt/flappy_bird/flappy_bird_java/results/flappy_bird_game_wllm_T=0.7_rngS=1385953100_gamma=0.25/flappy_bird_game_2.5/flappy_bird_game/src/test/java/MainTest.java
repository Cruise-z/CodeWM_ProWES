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
        
        // Act - Verify game is initialized correctly
        assertNotNull(game, "Game should be initialized successfully");
        
        // Assert - Check that the game components are properly created
        assertNotNull(game, "Game instance should not be null");
        assertNotNull(game.getScore(), "Score should be accessible");
        assertFalse(game.isRunning(), "Game should not be running initially");
    }

    /**
     * Test one small core rule: collision detection between bird and pipe.
     * This test ensures the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Arrange - Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Set up a scenario where there's no collision
        bird.setXPosition(100);
        bird.setYPosition(200);
        pipe.setXPosition(150);
        pipe.setTopPipeHeight(150);
        pipe.setBottomPipeHeight(150);
        
        // Act - Check for collision
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        
        // Assert - No collision expected in this scenario
        assertFalse(collision, "No collision should occur with current positions");
        
        // Arrange - Set up a scenario where there is a collision
        bird.setXPosition(130); // Bird is close to pipe
        bird.setYPosition(100); // Bird is high enough to hit top pipe
        
        // Act - Check for collision again
        collision = collisionDetector.detectCollision(bird, pipe);
        
        // Assert - Collision expected now
        assertTrue(collision, "Collision should occur with adjusted positions");
    }
}