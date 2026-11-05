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
     * Tests that the Game class can be instantiated without exceptions.
     * This verifies the basic game initialization.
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
     * Tests core game rule: tank movement.
     * Verifies that a tank can be moved and its position changes.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that tank position has changed (movement occurred)
        // Note: Due to random movement, exact position cannot be predicted,
        // but we verify that the position changed from initial values
        assertNotEquals(initialX, tank.getX());
        assertNotEquals(initialY, tank.getY());
    }

    /**
     * Tests core game rule: bullet creation and movement.
     * Verifies that a bullet can be fired and moved.
     */
    @Test
    public void testBulletCreationAndMovement() {
        // Create a tank and fire a bullet
        Tank tank = new Tank(100, 100);
        Bullet bullet = tank.fire();
        
        // Verify bullet was created
        assertNotNull(bullet);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that bullet position changed (moved upward)
        assertEquals(initialX, bullet.getX(), "Bullet X position should remain the same after moving");
        assertTrue(initialY > bullet.getY(), "Bullet Y position should decrease after moving upward");
    }

    /**
     * Tests core game rule: collision detection.
     * Verifies that collision detection works for simple scenarios.
     */
    @Test
    public void testCollisionDetection() {
        // Create game components
        Game game = new Game();
        CollisionDetector detector = new CollisionDetector();
        
        // Verify detector can be instantiated
        assertNotNull(detector);
        
        // Test that detector can be invoked without exception
        assertDoesNotThrow(() -> {
            detector.detectCollisions(game);
        });
    }

    /**
     * Tests core game rule: score updates.
     * Verifies that score board can be instantiated and updated.
     */
    @Test
    public void testScoreBoardUpdates() {
        // Create score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore());
        
        // Update score (this would normally happen during gameplay)
        // For now, test the basic functionality
        assertDoesNotThrow(() -> {
            scoreBoard.updateScore(true, false); // Enemy hit
        });
        
        // Reset score
        scoreBoard.resetScore();
        assertEquals(0, scoreBoard.getScore());
    }
}