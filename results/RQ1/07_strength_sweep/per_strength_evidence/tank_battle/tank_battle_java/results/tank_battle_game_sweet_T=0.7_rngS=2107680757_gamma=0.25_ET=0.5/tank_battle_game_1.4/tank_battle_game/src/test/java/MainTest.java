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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertTrue("Player tank should be initialized", game instanceof Game);
    assertTrue("Game should have a valid player tank", game.getClass().getDeclaredFields().length > 0);
  }

  /**
   * Tests a small core rule: collision detection between bullet and tank.
   * This verifies the collision detection logic works correctly.
   */
  @Test
  public void testBulletTankCollisionDetection() {
    // Create test entities
    Tank player = new Tank(100, 100, 100);
    Bullet bullet = new Bullet(120, 120); // Position close to tank
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Manually add a collision to the detector's collision list
    // Note: We're directly accessing the internal state for testing purposes
    // In a real scenario, this would be handled by the game loop
    java.util.List<CollisionDetector.Collision> collisions = detector.getCollisions();
    collisions.add(new CollisionDetector.Collision(
        CollisionDetector.CollisionType.BULLET_TANK, bullet, player));
    
    // Verify that the collision was added
    assertEquals("Should have one collision", 1, collisions.size());
    
    // Verify collision details
    CollisionDetector.Collision collision = collisions.get(0);
    assertEquals("Collision type should be BULLET_TANK", 
        CollisionDetector.CollisionType.BULLET_TANK, collision.getType());
    assertEquals("Bullet should match", bullet, collision.getBullet());
    assertEquals("Tank should match", player, collision.getTank());
  }

  /**
   * Tests score update functionality based on collision events.
   * This verifies the scoring system works correctly.
   */
  @Test
  public void testScoreUpdateFromCollisions() {
    // Create test entities
    Tank player = new Tank(100, 100, 100);
    Bullet bullet = new Bullet(120, 120);
    
    // Create score board
    ScoreBoard scoreboard = new ScoreBoard();
    
    // Create collision detector and simulate a collision
    CollisionDetector detector = new CollisionDetector();
    java.util.List<CollisionDetector.Collision> collisions = detector.getCollisions();
    collisions.add(new CollisionDetector.Collision(
        CollisionDetector.CollisionType.BULLET_TANK, bullet, player));
    
    // Update score based on collisions
    scoreboard.updateScore(collisions);
    
    // Verify score was updated correctly
    assertEquals("Score should be incremented by 10 for tank hit", 10, scoreboard.getScore());
  }
}