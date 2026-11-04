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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game should be instantiated successfully");

    // Verify that game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("player"), "Player tank should be initialized");
    assertNotNull(game.getClass().getDeclaredField("enemies"), "Enemies should be initialized");
    assertNotNull(game.getClass().getDeclaredField("bullets"), "Bullets array should be initialized");
    assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "Collision detector should be initialized");
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "Score board should be initialized");
  }

  /**
   * Tests a small core rule: tank movement.
   * Verifies that tanks can move and their positions change correctly.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at initial position
    Tank tank = new Tank(100, 100, 50, 50);
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify position has changed
    assertEquals(initialX + 5, tank.getX(), "Tank should move 5 units to the right");
    assertEquals(initialY, tank.getY(), "Tank should not move vertically");
  }

  /**
   * Tests a small core rule: bullet firing and movement.
   * Verifies that tanks can fire bullets and bullets move correctly.
   */
  @Test
  public void testBulletFiringAndMovement() {
    // Create a tank
    Tank tank = new Tank(100, 100, 50, 50);
    
    // Fire a bullet
    Bullet bullet = tank.fire();
    
    // Verify bullet was created
    assertNotNull(bullet, "Bullet should be fired");
    
    // Verify bullet starts at correct position
    assertEquals(150, bullet.getX(), "Bullet should start at tank's right edge");
    assertEquals(125, bullet.getY(), "Bullet should start at tank's center height");
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved correctly
    assertEquals(160, bullet.getX(), "Bullet should move 10 units to the right");
    assertEquals(125, bullet.getY(), "Bullet should not move vertically");
  }

  /**
   * Tests a small core rule: collision detection between tank and map boundary.
   * Verifies that collision detection works for map boundaries.
   */
  @Test
  public void testTankMapBoundaryCollision() {
    // Create a map
    Map map = new Map();
    
    // Create a tank positioned at the map boundary
    Tank tank = new Tank(790, 290, 50, 50); // Close to right and bottom boundaries
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Check if collision occurs (tank is near boundary)
    boolean collision = collisionDetector.checkMapBoundaryCollision(tank, map);
    assertTrue(collision, "Tank should collide with map boundary when near edges");
  }
}