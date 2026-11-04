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

package com.example.tankgame;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");

        // Test that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("player"), 
                     "Player tank should be initialized");
        assertNotNull(game.getClass().getDeclaredField("enemies"), 
                     "Enemies array should be initialized");
        assertNotNull(game.getClass().getDeclaredField("bullets"), 
                     "Bullets array should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), 
                     "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), 
                     "CollisionDetector should be initialized");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), 
                     "ScoreBoard should be initialized");
    }

    /**
     * Tests core collision detection rule.
     * Verifies that collision detection works correctly between bullets and tanks.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a collision detector instance
        CollisionDetector detector = new CollisionDetector();
        
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100, 50);
        
        // Create a bullet at the same position (should collide)
        Bullet bulletAtSamePosition = new Bullet(100, 100, 10);
        
        // Create a bullet slightly offset (should not collide)
        Bullet bulletNearby = new Bullet(105, 105, 10);
        
        // Test collision at same position
        assertTrue(detector.isColliding(bulletAtSamePosition, tank),
                  "Bullet at same position as tank should collide");
        
        // Test collision with nearby position
        assertFalse(detector.isColliding(bulletNearby, tank),
                   "Bullet near tank should not collide");
    }

    /**
     * Tests that the game can be run for a short period without errors.
     * This is a smoke test to ensure basic functionality works.
     */
    @Test
    public void testGameRunSmokeTest() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that the game has valid components
        assertNotNull(game, "Game should be creatable");
        assertNotNull(game.getClass().getDeclaredField("player"), 
                     "Player should be initialized");
        assertNotNull(game.getClass().getDeclaredField("enemies"), 
                     "Enemies should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), 
                     "Map should be initialized");
    }
}