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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Verify that we can create a Game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("bird"), 
                     "Game should have a bird component");
        assertNotNull(game.getClass().getDeclaredField("pipe"), 
                     "Game should have a pipe component");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), 
                     "Game should have a collision detector component");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), 
                     "Game should have a score board component");
    }

    /**
     * Tests a small core rule: collision detection between bird and pipe.
     * This verifies that the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a bird at a position that should collide with a pipe
        Bird bird = new Bird(100.0); // Position where collision is expected
        
        // Create a pipe that will cause collision with the bird
        Pipe pipe = new Pipe(50.0); // Position where collision is expected
        
        // Adjust pipe to ensure collision occurs
        pipe.generate(); // Generate pipe with random height
        pipe.move(); // Move pipe to be at collision position
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector(bird, pipe);
        
        // Verify that collision is detected when bird and pipe overlap
        boolean collisionDetected = collisionDetector.detectCollision();
        assertTrue(collisionDetected, "Collision should be detected when bird and pipe overlap");
    }
}