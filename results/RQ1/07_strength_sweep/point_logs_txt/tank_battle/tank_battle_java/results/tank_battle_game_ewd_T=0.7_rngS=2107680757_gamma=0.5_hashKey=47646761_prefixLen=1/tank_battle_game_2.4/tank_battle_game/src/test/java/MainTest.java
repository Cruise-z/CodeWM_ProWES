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
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Verify that game components are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemy tanks should be initialized");
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    }

    /**
     * Tests a small core rule: bullet movement.
     * Verifies that bullets move correctly after being fired.
     */
    @Test
    public void testBulletMovement() {
        // Create a tank and fire a bullet
        Tank tank = new Tank(100, 100);
        tank.setDirection(1, 0); // Move right
        
        Bullet bullet = tank.fire();
        assertNotNull(bullet, "Bullet should be fired");
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved in the correct direction
        assertEquals(initialX + 5, bullet.getX(), "Bullet should move right by 5 units");
        assertEquals(initialY, bullet.getY(), "Bullet should not move vertically");
    }

    /**
     * Tests collision detection between bullet and tank.
     * Verifies the core collision rule implementation.
     */
    @Test
    public void testBulletTankCollision() {
        // Create a tank and a bullet
        Tank tank = new Tank(50, 50);
        Bullet bullet = new Bullet(55, 55, 1, 0); // Bullet moving right towards tank
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Simulate collision (they are close enough to collide)
        boolean collisionDetected = collisionDetector.isColliding(bullet, tank);
        assertTrue(collisionDetected, "Bullet and tank should collide");
        
        // Test with non-colliding case
        Bullet bullet2 = new Bullet(100, 100, 1, 0); // Bullet far from tank
        boolean noCollision = collisionDetector.isColliding(bullet2, tank);
        assertFalse(noCollision, "Bullet and tank should not collide when far apart");
    }
}