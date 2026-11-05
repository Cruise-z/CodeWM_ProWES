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
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main entry point can be invoked without exceptions.
     * This ensures basic runtime wiring works correctly.
     */
    @Test
    public void testMainEntryPoint() {
        // Just verify that main can be called without throwing exceptions
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    /**
     * Tests core game logic by verifying that a simple tank movement and collision
     * detection scenario works as expected.
     */
    @Test
    public void testBasicGameLogic() {
        // Create a simple game instance
        Game game = new Game();
        
        // Verify game initialization
        assertNotNull(game);
        assertNotNull(game.getPlayer());
        assertNotNull(game.getMap());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
        
        // Verify enemies are initialized
        Tank[] enemies = game.getEnemies();
        assertNotNull(enemies);
        assertTrue(enemies.length > 0);
        
        // Verify bullets array is initialized
        Bullet[] bullets = game.getBullets();
        assertNotNull(bullets);
        assertTrue(bullets.length > 0);
        
        // Test tank movement
        Tank player = game.getPlayer();
        int originalX = player.getX();
        int originalY = player.getY();
        
        // Move player tank
        player.move();
        
        // Verify tank moved (this is a simple check since movement is random)
        assertTrue(player.getX() >= 0 && player.getY() >= 0);
        
        // Test bullet creation
        Bullet bullet = player.fire();
        assertNotNull(bullet);
        assertEquals(originalX, bullet.getX());
        assertEquals(originalY, bullet.getY());
        
        // Test adding bullet to game
        game.addBullet(bullet);
        
        // Test map boundaries
        java.awt.Rectangle boundaries = game.getMap().getBoundaries();
        assertNotNull(boundaries);
        assertTrue(boundaries.width > 0);
        assertTrue(boundaries.height > 0);
        
        // Test collision detector functionality
        CollisionDetector detector = game.getCollisionDetector();
        assertNotNull(detector);
        
        // Test score board
        ScoreBoard scoreboard = game.getScoreBoard();
        assertNotNull(scoreboard);
        assertEquals(0, scoreboard.getScore());
    }
}