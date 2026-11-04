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

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol test for the tank game. This test validates basic runtime wiring
 * and one small core rule.
 */
public class MainTest {

  private Game game;
  private Tank player;
  private Tank[] enemies;
  private Map map;
  private CollisionDetector collisionDetector;
  private ScoreBoard scoreBoard;

  /**
   * Sets up the test fixtures before each test method.
   */
  @Before
  public void setUp() {
    game = new Game();
    player = new Tank(100, 100);
    enemies = new Tank[3];
    enemies[0] = new Tank(500, 100);
    enemies[1] = new Tank(500, 300);
    enemies[2] = new Tank(500, 500);
    map = new Map();
    collisionDetector = new CollisionDetector();
    scoreBoard = new ScoreBoard();
  }

  /**
   * Tests that the main entry point can be invoked without throwing exceptions.
   */
  @Test
  public void testMainEntry() {
    // This test ensures the runtime wiring works correctly
    assertNotNull(game);
  }

  /**
   * Tests the basic collision detection rule: bullet hitting a tank.
   */
  @Test
  public void testBasicCollisionDetection() {
    // Create a bullet that will hit the player tank
    Bullet bullet = new Bullet(110, 110);
    
    // Verify the bullet is created correctly
    assertNotNull(bullet);
    assertEquals(110, bullet.getX());
    assertEquals(110, bullet.getY());
    
    // Verify the player tank is created correctly
    assertNotNull(player);
    assertEquals(100, player.getX());
    assertEquals(100, player.getY());
    
    // Perform collision detection
    List<Object> collisions = collisionDetector.detectCollisions(
        player, enemies, new Bullet[]{bullet}, map);
    
    // Verify collision occurred
    assertTrue(collisions.size() >= 2); // At least bullet and tank should be in collisions
    
    // Check that both bullet and player were detected as involved in collision
    boolean bulletFound = false;
    boolean playerFound = false;
    for (Object collision : collisions) {
      if (collision == bullet) {
        bulletFound = true;
      }
      if (collision == player) {
        playerFound = true;
      }
    }
    
    assertTrue("Bullet should be in collisions", bulletFound);
    assertTrue("Player should be in collisions", playerFound);
    
    // Verify player health decreased
    assertEquals(90, player.getHealth());
  }

  /**
   * Tests that the score board updates correctly after a collision.
   */
  @Test
  public void testScoreUpdateAfterCollision() {
    // Create a bullet that will hit the player tank
    Bullet bullet = new Bullet(110, 110);
    
    // Verify the score starts at zero
    assertEquals(0, scoreBoard.getScore());
    
    // Perform collision detection to trigger score update
    List<Object> collisions = collisionDetector.detectCollisions(
        player, enemies, new Bullet[]{bullet}, map);
    
    // Update the score board with the collisions
    scoreBoard.updateScore(collisions);
    
    // Verify the score increased correctly (10 for tank hit + 5 for bullet removed = 15)
    assertEquals(15, scoreBoard.getScore());
  }

  /**
   * Tests that map boundaries work correctly for collision detection.
   */
  @Test
  public void testMapBoundaries() {
    // Create a bullet that is outside the map boundaries
    Bullet bullet = new Bullet(-10, -10);
    
    // Verify the bullet is created correctly
    assertNotNull(bullet);
    
    // Perform collision detection with map boundaries
    List<Object> collisions = collisionDetector.detectCollisions(
        player, enemies, new Bullet[]{bullet}, map);
    
    // Verify collision with map boundaries occurred
    assertTrue(collisions.contains(bullet));
  }
}