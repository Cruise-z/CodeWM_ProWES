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
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  private Game game;
  private Tank player;
  private Tank[] enemies;
  private Map map;
  private CollisionDetector collisionDetector;
  private ScoreBoard scoreBoard;

  /**
   * Sets up the test environment before each test method.
   */
  @Before
  public void setUp() {
    game = new Game();
    player = new Tank(100, 100);
    enemies = new Tank[]{new Tank(500, 100), new Tank(500, 300), new Tank(500, 500)};
    map = new Map();
    collisionDetector = new CollisionDetector();
    scoreBoard = new ScoreBoard();
  }

  /**
   * Tests that the main game class can be instantiated and run without errors.
   */
  @Test
  public void testGameInitialization() {
    assertNotNull("Game should be initialized", game);
  }

  /**
   * Tests that the player tank is correctly initialized.
   */
  @Test
  public void testPlayerTankInitialization() {
    assertNotNull("Player tank should be initialized", player);
    assertEquals("Player tank X coordinate should be 100", 100, player.getX());
    assertEquals("Player tank Y coordinate should be 100", 100, player.getY());
    assertEquals("Player tank health should be 100", 100, player.getHealth());
  }

  /**
   * Tests that enemy tanks are correctly initialized.
   */
  @Test
  public void testEnemyTanksInitialization() {
    assertNotNull("Enemies array should be initialized", enemies);
    assertEquals("Should have 3 enemies", 3, enemies.length);
    
    // Check first enemy
    assertEquals("First enemy X coordinate should be 500", 500, enemies[0].getX());
    assertEquals("First enemy Y coordinate should be 100", 100, enemies[0].getY());
    
    // Check second enemy
    assertEquals("Second enemy X coordinate should be 500", 500, enemies[1].getX());
    assertEquals("Second enemy Y coordinate should be 300", 300, enemies[1].getY());
    
    // Check third enemy
    assertEquals("Third enemy X coordinate should be 500", 500, enemies[2].getX());
    assertEquals("Third enemy Y coordinate should be 500", 500, enemies[2].getY());
  }

  /**
   * Tests that the map boundaries are correctly set.
   */
  @Test
  public void testMapBoundaries() {
    assertNotNull("Map should be initialized", map);
    Rectangle boundaries = map.getBoundaries();
    assertNotNull("Map boundaries should not be null", boundaries);
    assertEquals("Map width should be 800", 800, boundaries.width);
    assertEquals("Map height should be 600", 600, boundaries.height);
  }

  /**
   * Tests that collision detector is correctly initialized.
   */
  @Test
  public void testCollisionDetectorInitialization() {
    assertNotNull("Collision detector should be initialized", collisionDetector);
  }

  /**
   * Tests that score board is correctly initialized.
   */
  @Test
  public void testScoreBoardInitialization() {
    assertNotNull("Score board should be initialized", scoreBoard);
    assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
  }

  /**
   * Tests the basic collision detection functionality.
   */
  @Test
  public void testCollisionDetection() {
    // Create a bullet that will collide with the player
    Bullet bullet = new Bullet(100, 100);
    
    // Perform collision detection
    List<Object> collisions = collisionDetector.detectCollisions(
        player, enemies, new Bullet[]{bullet}, map);
    
    // Verify that a collision was detected
    assertTrue("Should detect at least one collision", collisions.size() > 0);
    
    // Verify the type of collision
    Object collision = collisions.get(0);
    assertTrue("Collision should be of type BulletTankCollisionEvent",
        collision instanceof CollisionDetector.BulletTankCollisionEvent);
  }

  /**
   * Tests that score updates work correctly for enemy destruction.
   */
  @Test
  public void testScoreUpdateForEnemyDestruction() {
    // Create a bullet that will collide with an enemy
    Bullet bullet = new Bullet(500, 100);
    
    // Perform collision detection
    List<Object> collisions = collisionDetector.detectCollisions(
        player, enemies, new Bullet[]{bullet}, map);
    
    // Update score based on collisions
    scoreBoard.updateScore(collisions);
    
    // Verify score was updated correctly
    assertEquals("Score should increase by 100 for enemy destruction", 
        100, scoreBoard.getScore());
  }
}