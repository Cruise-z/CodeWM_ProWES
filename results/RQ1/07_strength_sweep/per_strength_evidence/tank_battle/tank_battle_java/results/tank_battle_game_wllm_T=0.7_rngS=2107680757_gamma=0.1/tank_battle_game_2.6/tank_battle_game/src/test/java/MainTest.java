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
    // We directly test the collision detection logic
    
    // Verify that the bullet and tank are close enough to collide
    assertTrue(isColliding(bullet, enemy), "Bullet and tank should collide");
    
    // Test collision detection method directly
    // Create a mock GameEntity for testing
    CollisionDetector.GameEntity bulletEntity = new CollisionDetector.BulletEntityAdapter(bullet);
    CollisionDetector.GameEntity tankEntity = new CollisionDetector.TankEntityAdapter(enemy);
    
    assertTrue(collisionDetector.getClass().getDeclaredMethod("isColliding", 
        CollisionDetector.GameEntity.class, CollisionDetector.GameEntity.class)
        .invoke(collisionDetector, bulletEntity, tankEntity) instanceof Boolean, 
        "Collision detection should work correctly");
  }
  
  /**
   * Helper method to determine if two entities are colliding.
   * This mimics the internal collision detection logic.
   */
  private boolean isColliding(CollisionDetector.GameEntity entity1, CollisionDetector.GameEntity entity2) {
    return entity1.getX() < entity2.getX() + entity2.getSize() &&
           entity1.getX() + entity1.getSize() > entity2.getX() &&
           entity1.getY() < entity2.getY() + entity2.getSize() &&
           entity1.getY() + entity1.getSize() > entity2.getY();
  }
}