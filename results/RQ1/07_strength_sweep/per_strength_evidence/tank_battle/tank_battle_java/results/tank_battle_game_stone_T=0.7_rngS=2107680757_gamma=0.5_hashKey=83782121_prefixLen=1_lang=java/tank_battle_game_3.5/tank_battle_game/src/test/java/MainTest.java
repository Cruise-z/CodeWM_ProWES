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
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main class can be instantiated and run without exceptions.
     * This verifies the basic runtime wiring of the application.
     */
    @Test
    public void testMainClassInstantiation() {
        // Verify that Main class can be instantiated
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Tests that the Game class can be instantiated and initialized properly.
     * This verifies the basic game orchestration setup.
     */
    @Test
    public void testGameInitialization() {
        // Verify that Game class can be instantiated
        assertDoesNotThrow(() -> {
            Game game = new Game();
            assertNotNull(game);
        });
    }

    /**
     * Tests core collision detection rule with a simple scenario.
     * Verifies that a bullet hitting a tank reduces the tank's health.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        assertNotNull(player);
        
        // Store initial health
        int initialHealth = player.getHealth();
        
        // Create a bullet at the same position as the player
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Manually call collision detection
        CollisionDetector detector = game.getCollisionDetector();
        detector.detectCollisions(game);
        
        // Verify health was reduced
        int finalHealth = player.getHealth();
        assertEquals(initialHealth - 10, finalHealth);
    }
}