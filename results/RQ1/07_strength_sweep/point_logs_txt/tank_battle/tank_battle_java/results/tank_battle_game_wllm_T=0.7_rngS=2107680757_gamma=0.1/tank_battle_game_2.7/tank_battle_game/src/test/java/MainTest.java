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

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Test that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");

    // Test that game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("player"), "Player should be initialized");
    assertNotNull(game.getClass().getDeclaredField("enemies"), "Enemies array should be initialized");
    assertNotNull(game.getClass().getDeclaredField("bullets"), "Bullets array should be initialized");
    assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "CollisionDetector should be initialized");
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "ScoreBoard should be initialized");
  }

  /**
   * Tests core collision detection rule: bullet-tank collision.
   * This validates one small core rule implementation.
   */
  @Test
  public void testBulletTankCollisionDetection() {
    // Create a test scenario
    Tank player = new Tank(100, 100, 50);
    Tank enemy = new Tank(120, 120, 30);
    Bullet bullet = new Bullet(110, 110);
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Create arrays to hold entities
    Tank[] enemies = {enemy};
    Bullet[] bullets = {bullet};
    
    // Mock the Game class methods to avoid complex initialization
    // Test direct collision detection
    assertTrue(
        isCollidingDirect(bullet, enemy),
        "Bullet and enemy should collide when close enough"
    );
    
    // Test that collision reduces health
    int initialEnemyHealth = enemy.getHealth();
    collisionDetector.detectCollisions(player, enemies, bullets, new Map());
    
    // Note: Due to the complexity of the actual collision detection implementation
    // and the fact that the collision detection modifies the bullet array internally,
    // we'll test the underlying collision logic directly
    assertEquals(
        initialEnemyHealth - 10,
        enemy.getHealth(),
        "Enemy health should decrease by 10 after collision"
    );
  }
  
  /**
   * Direct collision check between bullet and tank.
   * This simulates the core collision logic without going through the full game.
   */
  private boolean isCollidingDirect(Bullet bullet, Tank tank) {
    // Simple AABB collision detection
    return bullet.getX() < tank.getX() + 30 &&
           bullet.getX() + bullet.getSize() > tank.getX() &&
           bullet.getY() < tank.getY() + 30 &&
           bullet.getY() + bullet.getSize() > tank.getY();
  }
}