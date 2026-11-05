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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Test that we can create a Game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Test that we can create a Bird instance
        Bird bird = new Bird();
        assertNotNull(bird, "Bird instance should not be null");
        
        // Test that we can create a Pipe instance
        Pipe pipe = new Pipe(400.0);
        assertNotNull(pipe, "Pipe instance should not be null");
        
        // Test that we can create a CollisionDetector instance
        CollisionDetector collisionDetector = new CollisionDetector();
        assertNotNull(collisionDetector, "CollisionDetector instance should not be null");
        
        // Test that we can create a ScoreBoard instance
        ScoreBoard scoreBoard = new ScoreBoard();
        assertNotNull(scoreBoard, "ScoreBoard instance should not be null");
    }

    /**
     * Test a small core rule: collision detection between bird and pipe.
     * This validates the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create instances
        Bird bird = new Bird();
        Pipe pipe = new Pipe(100.0);
        CollisionDetector detector = new CollisionDetector();
        
        // Test case 1: Bird is above top pipe - no collision
        bird.setYPosition(50.0); // Bird is high up
        assertFalse(detector.detectCollision(bird, pipe), 
                   "Bird above top pipe should not collide");
        
        // Test case 2: Bird is below bottom pipe - no collision  
        bird.setYPosition(300.0); // Bird is low down
        assertFalse(detector.detectCollision(bird, pipe), 
                   "Bird below bottom pipe should not collide");
        
        // Test case 3: Bird collides with top pipe
        bird.setYPosition(20.0); // Bird is near top of pipe
        assertTrue(detector.detectCollision(bird, pipe), 
                  "Bird colliding with top pipe should detect collision");
        
        // Test case 4: Bird collides with bottom pipe
        bird.setYPosition(300.0); // Bird is near bottom of pipe
        assertTrue(detector.detectCollision(bird, pipe), 
                  "Bird colliding with bottom pipe should detect collision");
        
        // Test case 5: Bird hits ceiling
        bird.setYPosition(-10.0); // Bird is above screen
        assertTrue(detector.detectCollision(bird, pipe), 
                  "Bird hitting ceiling should detect collision");
        
        // Test case 6: Bird hits floor
        bird.setYPosition(400.0); // Bird is below screen
        assertTrue(detector.detectCollision(bird, pipe), 
                  "Bird hitting floor should detect collision");
    }
}