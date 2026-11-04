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
     * Tests basic runtime wiring by ensuring the game can be instantiated and run without exceptions.
     * This validates the core infrastructure setup.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Test that the game can run without throwing exceptions
        assertDoesNotThrow(() -> {
            game.run();
        }, "Game.run() should not throw exceptions during basic execution");
    }

    /**
     * Tests one small core rule: collision detection between a bullet and a tank.
     * This validates the collision detection logic works correctly.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank and a bullet
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX() + 10, player.getY() + 10);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Manually trigger collision detection
        CollisionDetector collisionDetector = game.getCollisionDetector();
        collisionDetector.detectCollisions(game);
        
        // Verify that the bullet was removed due to collision
        boolean bulletRemoved = true;
        for (Bullet b : game.getBullets()) {
            if (b == bullet) {
                bulletRemoved = false;
                break;
            }
        }
        assertTrue(bulletRemoved, "Bullet should be removed after collision with tank");
        
        // Verify that player health decreased
        assertEquals(90, player.getHealth(), "Player health should decrease by 10 after hit");
    }
}