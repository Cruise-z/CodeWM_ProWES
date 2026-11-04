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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a Game instance without exception
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Verify that game components are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemies array should be initialized");
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    }

    /**
     * Tests a small core rule: collision detection between bullet and tank.
     * This verifies the collision detection logic works correctly.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank and set its position
        Tank player = game.getPlayer();
        player.setX(100);
        player.setY(100);
        player.setHealth(10);
        
        // Create a bullet and position it to collide with the player
        Bullet bullet = new Bullet(110, 110);
        
        // Add the bullet to the game
        game.getBullets()[0] = bullet;
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the bullet was removed due to collision
        assertNull(game.getBullets()[0], "Bullet should be removed after collision");
        
        // Verify that player health was reduced
        assertEquals(9, player.getHealth(), "Player health should be reduced by 1 after collision");
    }
}