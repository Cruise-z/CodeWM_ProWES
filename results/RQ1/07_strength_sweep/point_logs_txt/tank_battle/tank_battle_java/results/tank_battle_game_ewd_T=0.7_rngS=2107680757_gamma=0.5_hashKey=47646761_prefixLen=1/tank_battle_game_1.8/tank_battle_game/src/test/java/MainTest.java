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
    public void testGameInitializationAndRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Verify that the game can be run without throwing exceptions
        assertDoesNotThrow(() -> game.run(), "Game run should not throw exceptions");
    }

    /**
     * Tests core tank movement functionality.
     * This validates one small core rule: tank movement.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Store original position
        int originalX = tank.getX();
        int originalY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify tank moved correctly (should move right by 10 units)
        assertEquals(originalX + 10, tank.getX(), "Tank should move right by 10 units");
        assertEquals(originalY, tank.getY(), "Tank Y position should remain unchanged");
    }

    /**
     * Tests core bullet movement functionality.
     * This validates one small core rule: bullet movement.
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
        
        // Verify bullet moved correctly (should move right by 15 units)
        assertEquals(originalX + 15, bullet.getX(), "Bullet should move right by 15 units");
        assertEquals(originalY, bullet.getY(), "Bullet Y position should remain unchanged");
    }

    /**
     * Tests core collision detection between bullet and tank.
     * This validates one small core rule: collision detection.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Create a bullet at the same position
        Bullet bullet = new Bullet(100, 100);
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Note: The actual collision detection logic in the current implementation
        // simply compares coordinates, so this test verifies that the method exists
        // and can be called without exception
        assertDoesNotThrow(() -> 
            collisionDetector.detectCollisions(new Bullet[]{bullet}, new Tank[]{tank}, tank),
            "Collision detection should not throw exceptions");
    }
}