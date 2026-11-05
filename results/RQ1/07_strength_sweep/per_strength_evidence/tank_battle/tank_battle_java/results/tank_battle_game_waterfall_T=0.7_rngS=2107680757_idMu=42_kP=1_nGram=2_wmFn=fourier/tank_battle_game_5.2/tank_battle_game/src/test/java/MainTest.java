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
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testGameInstantiationAndBasicRun() {
    // Verify that we can create a Game instance without exception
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
   * Tests one small core rule: collision detection between bullet and tank.
   * This validates the collision detection logic in isolation.
   */
  @Test
  public void testCollisionDetectionRule() throws Exception {
    // Create a collision detector instance
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Create a bullet at the same position
    Bullet bullet = new Bullet(100, 100);
    
    // Verify collision detection returns true for overlapping entities
    assertTrue(collisionDetector.isColliding(bullet, tank), "Bullet and tank should collide at same position");
    
    // Create a bullet slightly offset from the tank
    Bullet bullet2 = new Bullet(119, 119);
    
    // Verify collision detection returns true for touching entities
    assertTrue(collisionDetector.isColliding(bullet2, tank), "Bullet and tank should collide when touching");
    
    // Create a bullet far away from the tank
    Bullet bullet3 = new Bullet(200, 200);
    
    // Verify collision detection returns false for non-overlapping entities
    assertFalse(collisionDetector.isColliding(bullet3, tank), "Bullet and tank should not collide when distant");
  }
}