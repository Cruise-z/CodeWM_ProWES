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

package com.example.tankgame;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main entry point can be invoked without exceptions.
     * This validates the basic runtime wiring of the application.
     */
    @Test
    public void testMainEntryPoint() {
        // Just ensure the main method doesn't throw an exception
        // We don't actually run the game loop here to avoid infinite loops in tests
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests core game logic by verifying that a simple game state can be created
     * and that core entities are properly initialized.
     */
    @Test
    public void testCoreGameInitialization() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull(game.getPlayer());
        assertNotNull(game.getEnemies());
        assertNotNull(game.getBullets());
        assertNotNull(game.getMap());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
        
        // Verify player tank properties
        Tank player = game.getPlayer();
        assertEquals(100, player.getHealth());
        assertTrue(player.getX() >= 0);
        assertTrue(player.getY() >= 0);
        
        // Verify enemies are initialized
        Tank[] enemies = game.getEnemies();
        assertEquals(5, enemies.length);
        
        // Verify map boundaries
        Map map = game.getMap();
        assertNotNull(map.getBoundaries());
        assertEquals(800, map.getBoundaries().width);
        assertEquals(600, map.getBoundaries().height);
        
        // Verify score board
        ScoreBoard scoreBoard = game.getScoreBoard();
        assertEquals(0, scoreBoard.getScore());
    }

    /**
     * Tests that a tank can be created and moved.
     */
    @Test
    public void testTankMovement() {
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify tank moved (this is a simple check - exact movement depends on random behavior)
        assertNotEquals(initialX, tank.getX() || initialY != tank.getY());
    }

    /**
     * Tests that a bullet can be created and moved.
     */
    @Test
    public void testBulletMovement() {
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved upwards (Y coordinate decreased)
        assertTrue(bullet.getY() < initialY);
    }

    /**
     * Tests that a simple collision is detected between a bullet and tank.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create game components
        Game game = new Game();
        CollisionDetector detector = game.getCollisionDetector();
        
        // Create a bullet at same position as player
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Manually call collision detection
        detector.detectCollisions(game);
        
        // Verify player health was reduced
        assertTrue(player.getHealth() < 100); // Should be 90 after taking 10 damage
    }
}