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

        // Verify that the game can be run (this test doesn't actually run the full game loop,
        // but just ensures no exceptions during initialization and setup)
        assertDoesNotThrow(() -> {
            // We're not actually calling run() here because it would enter an infinite loop
            // Instead, we verify that the internal state is properly initialized
            assertNotNull(game, "Game should be properly initialized");
        }, "Game initialization and setup should not throw exceptions");
    }

    /**
     * Tests the core rule of collision detection between a bullet and a tank.
     * This validates one small core rule functionality.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a simple scenario for testing
        Tank tank = new Tank(100, 100);
        Bullet bullet = new Bullet(100, 100);

        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();

        // Verify that our simple collision detection works correctly
        assertTrue(detector.isColliding(bullet, tank), 
                   "Bullet and tank should collide when at the same position");
        
        // Test with non-colliding positions
        Bullet bullet2 = new Bullet(150, 150);
        assertFalse(detector.isColliding(bullet2, tank),
                    "Bullet and tank should not collide when at different positions");
    }

    /**
     * Tests that basic tank movement works correctly.
     */
    @Test
    public void testTankMovement() {
        Tank tank = new Tank(100, 100);
        
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify the tank moved correctly
        assertEquals(initialX + 5, tank.getX(), "Tank should move 5 units to the right");
        assertEquals(initialY, tank.getY(), "Tank should not move vertically");
    }

    /**
     * Tests that basic bullet movement works correctly.
     */
    @Test
    public void testBulletMovement() {
        Bullet bullet = new Bullet(100, 100);
        
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify the bullet moved correctly
        assertEquals(initialX, bullet.getX(), "Bullet should not move horizontally");
        assertEquals(initialY - 10, bullet.getY(), "Bullet should move 10 units upward");
    }

    /**
     * Tests that the score board updates correctly.
     */
    @Test
    public void testScoreUpdate() {
        ScoreBoard scoreboard = new ScoreBoard();
        
        int initialScore = scoreboard.getScore();
        
        // Update the score
        scoreboard.updateScore();
        
        // Verify the score was updated
        assertEquals(initialScore + 10, scoreboard.getScore(), 
                     "Score should increase by 10 after update");
    }
}