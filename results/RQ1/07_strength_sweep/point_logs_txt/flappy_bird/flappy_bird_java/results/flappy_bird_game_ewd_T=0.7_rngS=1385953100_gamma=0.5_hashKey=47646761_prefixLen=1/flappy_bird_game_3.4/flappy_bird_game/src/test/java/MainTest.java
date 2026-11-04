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
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game starts without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // This test ensures that the Main class can be executed without throwing
        // exceptions during the basic setup and execution flow.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: collision detection between bird and pipe.
     * Verifies that the collision detector correctly identifies when a bird
     * collides with a pipe.
     */
    @Test
    public void testCollisionDetection() {
        // Create a bird at a position that should collide with a pipe
        Bird bird = new Bird(100);
        // Create a pipe that will cause collision
        Pipe pipe = new Pipe(50);
        // Ensure the pipe generates heights that will cause collision
        pipe.generate();
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Verify that a collision is detected when the bird is in the pipe area
        boolean collision = collisionDetector.checkPipeCollision(bird, pipe);
        assertTrue(collision, "Collision should be detected when bird intersects with pipe");
    }
}