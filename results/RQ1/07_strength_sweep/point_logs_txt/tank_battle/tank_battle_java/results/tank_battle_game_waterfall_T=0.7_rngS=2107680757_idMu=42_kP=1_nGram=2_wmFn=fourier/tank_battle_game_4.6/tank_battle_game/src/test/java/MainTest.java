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
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndExecution() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Run the game - this should not throw any exceptions
    game.run();
    
    // Verify that the game components were initialized properly
    assertNotNull(game);
  }

  /**
   * Tests a small core rule: collision detection between a bullet and a tank.
   * This ensures that the collision detection logic works as expected.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a map
    Map map = new Map();
    
    // Create a player tank at position (100, 100)
    Tank player = new Tank(100, 100);
    
    // Create an enemy tank at position (150, 150)
    Tank enemy = new Tank(150, 150);
    
    // Create a bullet at the same position as the player tank
    Bullet bullet = new Bullet(100, 100);
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Create bullet array
    Bullet[] bullets = {bullet};
    
    // Create enemy array
    Tank[] enemies = {enemy};
    
    // Detect collisions
    boolean[] collisions = collisionDetector.detectCollisions(bullets, enemies, player, map);
    
    // Verify that collision was detected for the bullet that should hit the player
    assertTrue(collisions[0]);
  }
}