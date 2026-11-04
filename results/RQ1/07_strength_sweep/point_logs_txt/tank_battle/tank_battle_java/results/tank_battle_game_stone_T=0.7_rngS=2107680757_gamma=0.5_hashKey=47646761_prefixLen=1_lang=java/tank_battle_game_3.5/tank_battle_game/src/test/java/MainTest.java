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
     * Tests the basic collision detection rule.
     * Verifies that a bullet collides with a tank when they are close enough.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        assertNotNull(player, "Player tank should exist");
        
        // Create a bullet at the same position as the player
        Bullet bullet = new Bullet(player.getX(), player.getY());
        assertNotNull(bullet, "Bullet should be creatable");
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Verify the bullet was added
        Bullet[] bullets = game.getBullets();
        assertEquals(1, bullets.length, "There should be one bullet");
        assertSame(bullet, bullets[0], "The added bullet should be the same instance");
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify the bullet was removed due to collision
        bullets = game.getBullets();
        assertEquals(0, bullets.length, "Bullet should be removed after collision");
        
        // Verify player health decreased
        assertEquals(90, player.getHealth(), "Player health should decrease by 10");
    }
}