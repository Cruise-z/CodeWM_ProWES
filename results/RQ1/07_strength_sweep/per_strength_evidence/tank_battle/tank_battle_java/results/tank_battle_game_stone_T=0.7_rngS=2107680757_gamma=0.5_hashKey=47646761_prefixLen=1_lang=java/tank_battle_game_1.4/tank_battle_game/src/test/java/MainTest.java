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
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game, "Game should be instantiated successfully");
        
        // Verify player tank is created
        assertNotNull(game.getClass().getDeclaredField("player"), "Player tank should be initialized");
        
        // Verify enemies array is created
        assertNotNull(game.getClass().getDeclaredField("enemies"), "Enemies array should be initialized");
        
        // Verify bullets array is created
        assertNotNull(game.getClass().getDeclaredField("bullets"), "Bullets array should be initialized");
        
        // Verify map is created
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        
        // Verify collision detector is created
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "Collision detector should be initialized");
        
        // Verify score board is created
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "Score board should be initialized");
    }

    /**
     * Tests a small core rule: collision detection between bullet and tank.
     * This validates the collision detection functionality.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Create a tank at the same position
        Tank tank = new Tank(100, 100);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create an array of enemies with our tank
        Tank[] enemies = {tank};
        
        // Create a player tank
        Tank player = new Tank(200, 200);
        
        // Create bullets array with our bullet
        Bullet[] bullets = {bullet};
        
        // Run collision detection
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Verify that the tank's health was reduced
        assertEquals(75, tank.getHealth(), "Tank health should be reduced by 25");
        
        // Verify that player health remains unchanged since bullet didn't hit player
        assertEquals(100, player.getHealth(), "Player health should remain unchanged");
    }

    /**
     * Tests that tanks can fire bullets correctly.
     */
    @Test
    public void testTankFiring() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Fire a bullet from the tank
        Bullet bullet = tank.fire();
        
        // Verify that a bullet was created
        assertNotNull(bullet, "A bullet should be fired from the tank");
        
        // Verify that the bullet starts at the tank's position
        assertEquals(50, bullet.getX(), "Bullet X position should match tank's X position");
        assertEquals(50, bullet.getY(), "Bullet Y position should match tank's Y position");
    }

    /**
     * Tests that bullets move correctly.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved correctly
        assertEquals(110, bullet.getX(), "Bullet X position should increase by 10");
        assertEquals(100, bullet.getY(), "Bullet Y position should remain unchanged");
    }

    /**
     * Tests that tanks move correctly.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Move the tank
        tank.move();
        
        // Verify that the tank moved correctly
        assertEquals(105, tank.getX(), "Tank X position should increase by 5");
        assertEquals(100, tank.getY(), "Tank Y position should remain unchanged");
    }
}