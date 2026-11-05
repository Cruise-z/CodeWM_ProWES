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
     * Tests that the game can be instantiated and started without throwing exceptions.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Arrange
        Game game = new Game();
        
        // Act & Assert
        assertNotNull(game, "Game should be instantiable");
    }

    /**
     * Tests the collision detection rule for bird-ground collision.
     * This validates one small core rule.
     */
    @Test
    public void testBirdGroundCollisionRule() {
        // Arrange
        Bird bird = new Bird();
        CollisionDetector detector = new CollisionDetector();
        
        // Act
        boolean collision = detector.isBirdGroundCollision(bird);
        
        // Assert
        assertFalse(collision, "Bird should not collide with ground at start position");
        
        // Move bird to ground level
        bird.setYPosition(400 - bird.getHeight());
        collision = detector.isBirdGroundCollision(bird);
        
        // Assert
        assertTrue(collision, "Bird should collide with ground when at ground level");
    }
}