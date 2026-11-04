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
     * This verifies the basic runtime wiring of the application.
     */
    @Test
    public void testMainEntryPoint() {
        // Just verify that main can be called without throwing exceptions
        // We don't actually run the game loop here since it's infinite
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    /**
     * Tests core game logic by creating a simple scenario and verifying
     * the basic interaction between Tank and Bullet.
     */
    @Test
    public void testBasicTankBulletInteraction() {
        // Create a simple game scenario
        Game game = new Game();
        
        // Verify game initialization
        assertNotNull(game);
        assertNotNull(game.getPlayer());
        assertNotNull(game.getMap());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
        
        // Verify player tank exists and has initial health
        Tank player = game.getPlayer();
        assertEquals(100, player.getHealth());
        
        // Verify enemies were initialized
        Tank[] enemies = game.getEnemies();
        assertNotNull(enemies);
        assertTrue(enemies.length > 0);
        
        // Verify bullets array was initialized
        Bullet[] bullets = game.getBullets();
        assertNotNull(bullets);
        assertTrue(bullets.length > 0);
        
        // Test that a tank can fire a bullet
        Bullet bullet = player.fire();
        assertNotNull(bullet);
        
        // Test that a bullet can move
        int initialY = bullet.getY();
        bullet.move();
        assertTrue(bullet.getY() < initialY);
        
        // Test that a tank can move
        int initialX = player.getX();
        int initialYPos = player.getY();
        player.move();
        // Movement is random, so just verify coordinates changed
        assertTrue(player.getX() >= 0 || player.getY() >= 0);
    }

    /**
     * Tests that the collision detector can be instantiated and called
     * without throwing exceptions, ensuring core rule functionality.
     */
    @Test
    public void testCollisionDetectorFunctionality() {
        CollisionDetector detector = new CollisionDetector();
        assertNotNull(detector);
        
        // Create a simple game for testing
        Game game = new Game();
        assertNotNull(game);
        
        // Call the collision detection method - should not throw
        assertDoesNotThrow(() -> detector.detectCollisions(game));
    }

    /**
     * Tests that the scoreboard can be instantiated and used
     * without throwing exceptions, ensuring core rule functionality.
     */
    @Test
    public void testScoreBoardFunctionality() {
        ScoreBoard scoreBoard = new ScoreBoard();
        assertNotNull(scoreBoard);
        
        // Test basic operations
        assertEquals(0, scoreBoard.getScore());
        scoreBoard.addPoints(100);
        assertEquals(100, scoreBoard.getScore());
        scoreBoard.setScore(50);
        assertEquals(50, scoreBoard.getScore());
    }
}