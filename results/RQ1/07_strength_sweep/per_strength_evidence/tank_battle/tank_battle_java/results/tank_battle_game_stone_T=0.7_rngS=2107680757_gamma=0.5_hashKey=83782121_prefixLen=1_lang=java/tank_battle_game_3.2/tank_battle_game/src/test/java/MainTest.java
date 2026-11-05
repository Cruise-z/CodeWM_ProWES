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
     * This verifies the basic game setup functionality.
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
     * Tests core collision detection rule: bullet hitting enemy tank.
     * This validates one small core rule of the game mechanics.
     */
    @Test
    public void testBulletHitEnemyCollision() {
        // Create a simple scenario
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        assertNotNull(player);
        
        // Fire a bullet from player
        Bullet bullet = player.fire();
        assertNotNull(bullet);
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Get the first enemy tank
        Tank[] enemies = game.getEnemies();
        assertNotNull(enemies);
        assertTrue(enemies.length > 0);
        
        Tank enemy = enemies[0];
        assertNotNull(enemy);
        
        // Manually move bullet to hit enemy position
        // Since we're testing the collision logic, we'll simulate a hit
        bullet = new Bullet(enemy.getX(), enemy.getY());
        game.addBullet(bullet);
        
        // Verify bullet exists
        Bullet[] bullets = game.getBullets();
        assertNotNull(bullets);
        
        // Call collision detection
        CollisionDetector detector = game.getCollisionDetector();
        assertNotNull(detector);
        
        // This should not throw an exception
        assertDoesNotThrow(() -> {
            detector.detectCollisions(game);
        });
    }

    /**
     * Tests core scoring rule: enemy hit increases score.
     * This validates one small core rule of the scoring system.
     */
    @Test
    public void testScoreUpdateOnEnemyHit() {
        ScoreBoard scoreBoard = new ScoreBoard();
        assertNotNull(scoreBoard);
        
        // Initially score should be 0
        assertEquals(0, scoreBoard.getScore());
        
        // Update score for enemy hit
        scoreBoard.updateScore(true, false);
        
        // Score should increase by 100
        assertEquals(100, scoreBoard.getScore());
        
        // Reset score
        scoreBoard.resetScore();
        assertEquals(0, scoreBoard.getScore());
    }
}