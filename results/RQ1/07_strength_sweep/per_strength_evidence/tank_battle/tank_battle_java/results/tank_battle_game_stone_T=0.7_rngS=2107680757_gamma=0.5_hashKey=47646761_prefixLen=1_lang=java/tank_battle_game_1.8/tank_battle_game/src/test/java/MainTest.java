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
        assertNotNull(game, "Game instance should not be null");

        // Verify that the game can be run (no exceptions thrown)
        assertDoesNotThrow(() -> game.run(), "Game.run() should not throw exceptions");
    }

    /**
     * Tests the basic core rule: collision detection between bullet and tank.
     * This validates one small core rule functionality.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a simple scenario for testing
        Tank tank = new Tank(100, 100);
        Bullet bullet = new Bullet(100, 100);

        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();

        // Verify that the bullet and tank are colliding
        assertTrue(collisionDetector.isColliding(bullet, tank), 
                   "Bullet and tank should be colliding at the same position");
    }

    /**
     * Tests that the score board correctly updates the score.
     */
    @Test
    public void testScoreBoardUpdate() {
        ScoreBoard scoreBoard = new ScoreBoard();
        int initialScore = scoreBoard.getScore();
        
        // Update the score
        scoreBoard.updateScore();
        
        // Verify that the score has increased
        assertEquals(initialScore + 10, scoreBoard.getScore(),
                     "Score should increase by 10 after update");
    }
}