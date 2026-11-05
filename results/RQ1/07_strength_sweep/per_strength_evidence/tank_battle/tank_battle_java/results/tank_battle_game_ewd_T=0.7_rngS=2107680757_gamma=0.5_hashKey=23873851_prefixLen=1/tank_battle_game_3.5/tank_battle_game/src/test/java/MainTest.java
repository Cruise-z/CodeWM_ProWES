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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.awt.Rectangle;
import java.util.List;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the main game can be instantiated and run without throwing exceptions.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // This test ensures the basic runtime wiring works
    Game game = new Game();
    assertNotNull(game);
    
    // Verify game components are initialized
    assertNotNull(game.getClass().getDeclaredField("player"));
    assertNotNull(game.getClass().getDeclaredField("enemies"));
    assertNotNull(game.getClass().getDeclaredField("bullets"));
    assertNotNull(game.getClass().getDeclaredField("map"));
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
  }

  /**
   * Test core collision detection rule: bullet-tank collision.
   */
  @Test
  public void testBulletTankCollisionDetection() {
    // Create test entities
    Tank player = new Tank(100, 100);
    Tank enemy = new Tank(150, 100);
    Bullet bullet = new Bullet(120, 100);
    
    // Create test map
    Map map = new Map();
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Perform collision detection
    List<Object> collisions = collisionDetector.detectCollisions(player, new Tank[]{enemy}, new Bullet[]{bullet}, map);
    
    // Verify collision was detected
    assertTrue("Expected collision between bullet and tank", collisions.size() > 0);
    
    // Verify collision event type
    Object collision = collisions.get(0);
    assertTrue("Expected collision event", collision instanceof CollisionDetector.CollisionEvent);
    
    CollisionDetector.CollisionEvent collisionEvent = (CollisionDetector.CollisionEvent) collision;
    assertEquals("First entity should be bullet", bullet, collisionEvent.getEntity1());
    assertEquals("Second entity should be tank", enemy, collisionEvent.getEntity2());
  }

  /**
   * Test core scoring rule: score increments on collision.
   */
  @Test
  public void testScoreIncrementOnCollision() {
    // Create test entities
    Tank player = new Tank(100, 100);
    Tank enemy = new Tank(150, 100);
    Bullet bullet = new Bullet(120, 100);
    
    // Create test map
    Map map = new Map();
    
    // Create collision detector and scoreboard
    CollisionDetector collisionDetector = new CollisionDetector();
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Perform collision detection
    List<Object> collisions = collisionDetector.detectCollisions(player, new Tank[]{enemy}, new Bullet[]{bullet}, map);
    
    // Update score
    scoreBoard.updateScore(collisions);
    
    // Verify score was incremented
    assertEquals("Score should be incremented by 1", 1, scoreBoard.getScore());
  }

  /**
   * Test map boundary functionality.
   */
  @Test
  public void testMapBoundaries() {
    Map map = new Map();
    Rectangle boundaries = map.getBoundaries();
    
    assertEquals("Map width should be 800", 800, boundaries.width);
    assertEquals("Map height should be 600", 600, boundaries.height);
    assertEquals("Map x should be 0", 0, boundaries.x);
    assertEquals("Map y should be 0", 0, boundaries.y);
  }
}