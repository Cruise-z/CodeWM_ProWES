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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertTrue(game instanceof Game, "Game should be instantiated successfully");
    
    // Verify that the player tank is initialized
    assertEquals(100, game.getPlayerHealth(), "Player tank should have default health of 100");
    
    // Verify that enemy tanks are initialized
    assertEquals(3, game.getEnemyCount(), "There should be 3 enemy tanks");
    
    // Verify that the map is initialized
    assertEquals(800, game.getMapWidth(), "Map width should be 800");
    assertEquals(600, game.getMapHeight(), "Map height should be 600");
    
    // Verify that collision detector is initialized
    assertTrue(game.getCollisionDetector() != null, "Collision detector should be initialized");
    
    // Verify that score board is initialized
    assertTrue(game.getScoreBoard() != null, "Score board should be initialized");
  }

  /**
   * Tests the core rule: collision detection between bullet and tank.
   * This validates one small core rule functionality.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create test entities
    Tank player = new Tank(100, 100);
    Bullet bullet = new Bullet(115, 115); // Positioned inside tank boundary
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Create arrays for collision detection
    Bullet[] bullets = {bullet};
    Tank[] enemies = {};
    
    // Perform collision detection
    boolean[][] collisions = detector.detectCollisions(bullets, enemies, player);
    
    // Verify that collision was detected
    assertTrue(collisions[0][0], "A collision should be detected between bullet and player tank");
  }
}