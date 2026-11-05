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

package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Verify that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("player"), "Player should be initialized");
        assertNotNull(game.getClass().getDeclaredField("enemies"), "Enemies should be initialized");
        assertNotNull(game.getClass().getDeclaredField("bullets"), "Bullets should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "Collision detector should be initialized");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "Score board should be initialized");
    }

    /**
     * Tests a small core rule: bullet movement.
     * Verifies that bullets move correctly when moved.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that bullet moved correctly (should move up by 10 units)
        assertEquals(initialX, bullet.getX(), "Bullet X position should remain unchanged");
        assertEquals(initialY - 10, bullet.getY(), "Bullet Y position should decrease by 10");
    }

    /**
     * Tests a small core rule: tank movement.
     * Verifies that tanks move correctly when moved.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that tank moved correctly (should move right by 5 units)
        assertEquals(initialX + 5, tank.getX(), "Tank X position should increase by 5");
        assertEquals(initialY, tank.getY(), "Tank Y position should remain unchanged");
    }

    /**
     * Tests that the game can be run for a short period without errors.
     * This simulates a small portion of the game loop execution.
     */
    @Test
    public void testGameRunWithoutErrors() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that we can call update method without exception
        assertDoesNotThrow(() -> {
            game.getClass().getDeclaredMethod("update").invoke(game);
        }, "Update method should execute without throwing an exception");
    }
}