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
     * This ensures basic runtime wiring works correctly.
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
     * Tests the basic collision detection rule: bullet should collide with tank
     * at the same position.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a simple test case with a bullet and tank at the same position
        Tank tank = new Tank(100, 100);
        Bullet bullet = new Bullet(100, 100);
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Test the collision detection directly
        boolean result = detector.isColliding(bullet, tank);
        assertTrue(result, "Bullet and tank should collide when at the same position");
    }

    /**
     * Tests that score board updates correctly.
     */
    @Test
    public void testScoreUpdate() {
        ScoreBoard scoreboard = new ScoreBoard();
        int initialScore = scoreboard.getScore();
        
        // Update score
        scoreboard.updateScore();
        
        int updatedScore = scoreboard.getScore();
        assertEquals(initialScore + 10, updatedScore, "Score should increase by 10");
    }
}