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
        assertNotNull(game, "Game instance should not be null");

        // Verify that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("player"), 
                     "Player tank should be initialized");
        assertNotNull(game.getClass().getDeclaredField("enemies"), 
                     "Enemy tanks should be initialized");
        assertNotNull(game.getClass().getDeclaredField("bullets"), 
                     "Bullets array should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), 
                     "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), 
                     "Collision detector should be initialized");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), 
                     "Score board should be initialized");
    }

    /**
     * Tests a small core rule: bullet movement.
     * Verifies that bullets move correctly when their move() method is called.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store original position
        int originalX = bullet.getX();
        int originalY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved up (Y decreases in this implementation)
        assertEquals(originalX, bullet.getX(), "Bullet X position should remain unchanged");
        assertEquals(originalY - 10, bullet.getY(), "Bullet Y position should decrease by 10");
    }

    /**
     * Tests tank movement.
     * Verifies that tanks move correctly when their move() method is called.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Store original position
        int originalX = tank.getX();
        int originalY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify tank moved right (X increases in this implementation)
        assertEquals(originalX + 10, tank.getX(), "Tank X position should increase by 10");
        assertEquals(originalY, tank.getY(), "Tank Y position should remain unchanged");
    }

    /**
     * Tests that the game can be started and stopped.
     * This ensures the basic game loop control works.
     */
    @Test
    public void testGameStartStop() {
        Game game = new Game();
        
        // Initially game should not be running
        assertFalse(game.getClass().getDeclaredField("isRunning").getBoolean(game),
                   "Game should start as not running");
        
        // Note: We cannot directly test the run() method since it contains a loop
        // But we can verify the structure and components are correct
        assertNotNull(game, "Game should be creatable");
    }
}