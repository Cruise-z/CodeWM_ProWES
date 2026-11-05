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
 * This test validates basic runtime wiring and one small core rule.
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
    assertNotNull("Game should be instantiated successfully", game);
  }

  /**
   * Tests that the player tank is correctly initialized.
   */
  @Test
  public void testPlayerTankInitialization() {
    assertNotNull("Player tank should be instantiated", player);
    assertEquals("Player tank X position should be correct", 100, player.getX());
    assertEquals("Player tank Y position should be correct", 100, player.getY());
    assertEquals("Player tank health should be correct", 100, player.getHealth());
  }

  /**
   * Tests that enemy tanks are correctly initialized.
   */
  @Test
  public void testEnemyTanksInitialization() {
    assertNotNull("Enemy tanks array should be instantiated", enemies);
    assertEquals("Enemy tanks array length should be correct", 3, enemies.length);
    
    Tank enemy1 = enemies[0];
    Tank enemy2 = enemies[1];
    Tank enemy3 = enemies[2];
    
    assertNotNull("Enemy tank 1 should be instantiated", enemy1);
    assertNotNull("Enemy tank 2 should be instantiated", enemy2);
    assertNotNull("Enemy tank 3 should be instantiated", enemy3);
    
    assertEquals("Enemy tank 1 X position should be correct", 500, enemy1.getX());
    assertEquals("Enemy tank 1 Y position should be correct", 100, enemy1.getY());
    
    assertEquals("Enemy tank 2 X position should be correct", 500, enemy2.getX());
    assertEquals("Enemy tank 2 Y position should be correct", 300, enemy2.getY());
    
    assertEquals("Enemy tank 3 X position should be correct", 500, enemy3.getX());
    assertEquals("Enemy tank 3 Y position should be correct", 500, enemy3.getY());
  }

  /**
   * Tests that the map boundaries are correctly initialized.
   */
  @Test
  public void testMapInitialization() {
    assertNotNull("Map should be instantiated", map);
    Rectangle boundaries = map.getBoundaries();
    assertNotNull("Map boundaries should be defined", boundaries);
    assertEquals("Map width should be correct", 800, boundaries.width);
    assertEquals("Map height should be correct", 600, boundaries.height);
  }

  /**
   * Tests that the collision detector is correctly initialized.
   */
  @Test
  public void testCollisionDetectorInitialization() {
    assertNotNull("Collision detector should be instantiated", collisionDetector);
  }

  /**
   * Tests that the score board is correctly initialized.
   */
  @Test
  public void testScoreBoardInitialization() {
    assertNotNull("Score board should be instantiated", scoreBoard);
    assertEquals("Initial score should be zero", 0, scoreBoard.getScore());
  }

  /**
   * Tests the basic core rule: bullet movement after firing.
   */
  @Test
  public void testBulletMovementAfterFiring() {
    // Fire a bullet from the player
    Bullet bullet = player.fire();
    assertNotNull("Bullet should be fired", bullet);
    
    // Store initial position
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Check that bullet has moved (should be above initial position due to negative velocity)
    assertTrue("Bullet Y position should decrease after moving upward", bullet.getY() < initialY);
    
    // Check that bullet X position remains the same (no horizontal movement)
    assertEquals("Bullet X position should remain unchanged", initialX, bullet.getX());
  }

  /**
   * Tests the basic core rule: tank movement.
   */
  @Test
  public void testTankMovement() {
    // Store initial position
    int initialY = player.getY();
    
    // Move the tank
    player.move();
    
    // Check that tank has moved downward
    assertTrue("Tank Y position should increase after moving downward", player.getY() > initialY);
  }
}