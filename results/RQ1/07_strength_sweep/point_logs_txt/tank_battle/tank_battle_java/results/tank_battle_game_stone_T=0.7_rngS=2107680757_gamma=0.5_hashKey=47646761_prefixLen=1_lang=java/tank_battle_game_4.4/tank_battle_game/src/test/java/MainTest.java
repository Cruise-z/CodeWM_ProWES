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
    public void testGameInitializationAndRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Verify that we can call run without exceptions
        assertDoesNotThrow(() -> game.run(), "Game run should not throw exceptions");
    }

    /**
     * Tests the basic tank movement functionality.
     * This verifies one small core rule: tanks move correctly.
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
        
        // Verify the tank moved correctly
        assertEquals(originalX + Tank.SPEED, tank.getX(), 
                     "Tank should move by its speed in the x-direction");
        assertEquals(originalY, tank.getY(), 
                     "Tank should not change y-position during horizontal movement");
    }

    /**
     * Tests the basic bullet creation and movement.
     * This verifies another core rule: bullets are created and move correctly.
     */
    @Test
    public void testBulletCreationAndMovement() {
        // Create a bullet at position (50, 50)
        Bullet bullet = new Bullet(50, 50);
        
        // Store original position
        int originalX = bullet.getX();
        int originalY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify the bullet moved correctly
        assertEquals(originalX + Bullet.SPEED, bullet.getX(),
                     "Bullet should move by its speed in the x-direction");
        assertEquals(originalY, bullet.getY(),
                     "Bullet should not change y-position during horizontal movement");
    }

    /**
     * Tests that the game properly initializes its components.
     * This verifies the initialization logic in the Game constructor.
     */
    @Test
    public void testGameComponentInitialization() {
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemy tanks array should be initialized");
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
        
        // Verify that player tank is at correct starting position
        assertEquals(100, game.getPlayer().getX(), "Player should start at x=100");
        assertEquals(100, game.getPlayer().getY(), "Player should start at y=100");
        
        // Verify that enemies are properly initialized
        assertEquals(3, game.getEnemies().length, "Should have 3 enemy tanks");
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull(game.getEnemies()[i], "Each enemy tank should be initialized");
            assertEquals(200 + i * 100, game.getEnemies()[i].getX(), 
                        "Enemy tank " + i + " should be positioned correctly");
        }
    }
}