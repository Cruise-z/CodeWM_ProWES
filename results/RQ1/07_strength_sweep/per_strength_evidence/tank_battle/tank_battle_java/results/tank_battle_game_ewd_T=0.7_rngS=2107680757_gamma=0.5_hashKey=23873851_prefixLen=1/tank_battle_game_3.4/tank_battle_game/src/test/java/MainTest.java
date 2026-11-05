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
  private Bullet[] bullets;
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
    enemies = new Tank[3];
    enemies[0] = new Tank(500, 100);
    enemies[1] = new Tank(500, 300);
    enemies[2] = new Tank(500, 500);
    bullets = new Bullet[0];
    map = new Map();
    collisionDetector = new CollisionDetector();
    scoreBoard = new ScoreBoard();
  }

  /**
   * Tests that the main game class can be instantiated without throwing exceptions.
   */
  @Test
  public void testGameInstantiation() {
    assertNotNull("Game should be instantiated successfully", game);
  }

  /**
   * Tests that the player tank is correctly initialized.
   */
  @Test
  public void testPlayerTankInitialization() {
    assertEquals("Player tank X coordinate should be 100", 100, player.getX());
    assertEquals("Player tank Y coordinate should be 100", 100, player.getY());
    assertEquals("Player tank health should be 100", 100, player.getHealth());
  }

  /**
   * Tests that enemy tanks are correctly initialized.
   */
  @Test
  public void testEnemyTanksInitialization() {
    assertEquals("Enemy tank 0 X coordinate should be 500", 500, enemies[0].getX());
    assertEquals("Enemy tank 0 Y coordinate should be 100", 100, enemies[0].getY());
    assertEquals("Enemy tank 1 X coordinate should be 500", 500, enemies[1].getX());
    assertEquals("Enemy tank 1 Y coordinate should be 300", 300, enemies[1].getY());
    assertEquals("Enemy tank 2 X coordinate should be 500", 500, enemies[2].getX());
    assertEquals("Enemy tank 2 Y coordinate should be 500", 500, enemies[2].getY());
  }

  /**
   * Tests that the map boundaries are correctly set.
   */
  @Test
  public void testMapBoundaries() {
    Rectangle boundaries = map.getBoundaries();
    assertEquals("Map width should be 800", 800, boundaries.width);
    assertEquals("Map height should be 600", 600, boundaries.height);
  }

  /**
   * Tests that a bullet can be fired from the player tank.
   */
  @Test
  public void testPlayerFiresBullet() {
    Bullet bullet = player.fire();
    assertNotNull("Bullet should be fired from player", bullet);
    assertEquals("Bullet X coordinate should be at tank center", 115, bullet.getX());
    assertEquals("Bullet Y coordinate should be at tank center", 115, bullet.getY());
  }

  /**
   * Tests that collision detection works correctly between player and enemy tanks.
   */
  @Test
  public void testPlayerEnemyCollisionDetection() {
    // Create a player and enemy that are close enough to collide
    Tank player = new Tank(100, 100);
    Tank enemy = new Tank(125, 125); // Close enough to collide
    
    List<Object> collisions = collisionDetector.detectCollisions(player, new Tank[]{enemy}, 
        new Bullet[0], map);
    
    assertTrue("Should detect collision between player and enemy", 
        !collisions.isEmpty() && collisions.get(0) instanceof CollisionDetector.CollisionEvent);
  }

  /**
   * Tests that score updates correctly based on collisions.
   */
  @Test
  public void testScoreUpdate() {
    // Initialize score board
    ScoreBoard scoreBoard = new ScoreBoard();
    assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
    
    // Simulate a collision event
    CollisionDetector.CollisionEvent collision = 
        new CollisionDetector.CollisionEvent(new Tank(100, 100), new Tank(125, 125));
    
    // Add collision to a list
    java.util.List<Object> collisions = new java.util.ArrayList<>();
    collisions.add(collision);
    
    // Update score
    scoreBoard.updateScore(collisions);
    
    assertEquals("Score should be incremented by 1", 1, scoreBoard.getScore());
  }
}