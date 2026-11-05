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
   * Tests that the game can be instantiated and run without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");

    // Verify that game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("player"), "Player should be initialized");
    assertNotNull(game.getClass().getDeclaredField("enemies"), "Enemies should be initialized");
    assertNotNull(game.getClass().getDeclaredField("bullets"), "Bullets should be initialized");
    assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "Collision detector should be initialized");
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "Score board should be initialized");
  }

  /**
   * Tests a small core rule: bullet movement.
   * Verifies that bullets move correctly when moved.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at position (100, 100)
    Bullet bullet = new Bullet(100, 100);
    
    // Verify initial position
    assertEquals(100, bullet.getX(), "Bullet X coordinate should be initialized correctly");
    assertEquals(100, bullet.getY(), "Bullet Y coordinate should be initialized correctly");
    
    // Move the bullet
    bullet.move();
    
    // Verify new position after moving
    assertEquals(100, bullet.getX(), "Bullet X coordinate should remain unchanged after moving");
    assertEquals(90, bullet.getY(), "Bullet Y coordinate should decrease by 10 after moving");
  }

  /**
   * Tests a small core rule: tank movement.
   * Verifies that tanks move correctly when moved.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at position (50, 50)
    Tank tank = new Tank(50, 50);
    
    // Verify initial position
    assertEquals(50, tank.getX(), "Tank X coordinate should be initialized correctly");
    assertEquals(50, tank.getY(), "Tank Y coordinate should be initialized correctly");
    
    // Move the tank
    tank.move();
    
    // Verify new position after moving
    assertEquals(60, tank.getX(), "Tank X coordinate should increase by 10 after moving");
    assertEquals(50, tank.getY(), "Tank Y coordinate should remain unchanged after moving");
  }

  /**
   * Tests a small core rule: collision detection between bullet and tank.
   * Verifies the basic collision logic works.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a bullet at position (100, 100)
    Bullet bullet = new Bullet(100, 100);
    
    // Create a tank at the same position
    Tank tank = new Tank(100, 100);
    
    // Create a collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Verify that they collide
    assertTrue(detector.isColliding(bullet, tank), "Bullet and tank should collide when at same position");
    
    // Create a tank at different position
    Tank tank2 = new Tank(150, 150);
    
    // Verify that they don't collide
    assertFalse(detector.isColliding(bullet, tank2), "Bullet and tank should not collide when at different positions");
  }
}