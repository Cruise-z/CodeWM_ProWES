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
import static org.junit.jupiter.api.Assertions.assertNotNull;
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
  public void testGameInitializationAndExecution() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all game components are properly initialized
    assertNotNull(game.getPlayer(), "Player tank should be initialized");
    assertNotNull(game.getEnemies(), "Enemy tanks should be initialized");
    assertNotNull(game.getBullets(), "Bullets array should be initialized");
    assertNotNull(game.getMap(), "Map should be initialized");
    assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
    assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    
    // Verify that the game has the expected number of enemies
    assertEquals(3, game.getEnemies().length, "There should be 3 enemy tanks");
    
    // Verify initial player tank position
    assertEquals(100, game.getPlayer().getX(), "Player tank X position should be 100");
    assertEquals(100, game.getPlayer().getY(), "Player tank Y position should be 100");
    
    // Verify initial enemy tank positions
    assertEquals(200, game.getEnemies()[0].getX(), "First enemy tank X position should be 200");
    assertEquals(200, game.getEnemies()[0].getY(), "First enemy tank Y position should be 200");
    
    assertEquals(300, game.getEnemies()[1].getX(), "Second enemy tank X position should be 300");
    assertEquals(200, game.getEnemies()[1].getY(), "Second enemy tank Y position should be 200");
    
    assertEquals(400, game.getEnemies()[2].getX(), "Third enemy tank X position should be 400");
    assertEquals(200, game.getEnemies()[2].getY(), "Third enemy tank Y position should be 200");
    
    // Verify initial bullet array is empty
    assertEquals(0, game.getBullets().length, "Initial bullets array should be empty");
    
    // Verify map boundaries
    assertNotNull(game.getMap().getBoundaries(), "Map boundaries should be available");
    
    // Verify score board initialization
    assertEquals(0, game.getScoreBoard().getScore(), "Initial score should be 0");
  }

  /**
   * Tests one small core rule: bullet movement and collision detection.
   * This validates the core game logic functionality.
   */
  @Test
  public void testBulletMovementAndCollision() {
    // Create a new game instance
    Game game = new Game();
    
    // Move the player tank to a known position
    game.getPlayer().move();
    game.getPlayer().move(); // Move twice to make it more noticeable
    
    // Player fires a bullet
    Bullet playerBullet = game.getPlayer().fire();
    assertNotNull(playerBullet, "Player should be able to fire a bullet");
    
    // Add the bullet to the game
    Bullet[] newBullets = new Bullet[game.getBullets().length + 1];
    System.arraycopy(game.getBullets(), 0, newBullets, 0, game.getBullets().length);
    newBullets[game.getBullets().length] = playerBullet;
    game.getBullets()[0] = playerBullet; // Direct assignment to update reference
    
    // Move the bullet
    playerBullet.move();
    playerBullet.move(); // Move twice
    
    // Verify bullet has moved
    assertEquals(110, playerBullet.getX(), "Bullet X position should have increased by 2*SPEED");
    assertEquals(100, playerBullet.getY(), "Bullet Y position should remain unchanged");
    
    // Create an enemy tank at the same position as the bullet
    Tank enemyTank = new Tank(110, 100);
    
    // Replace one of the enemies with our test tank
    game.getEnemies()[0] = enemyTank;
    
    // Perform collision detection
    game.getCollisionDetector().detectCollisions(game);
    
    // Verify that the enemy tank health was reduced
    assertEquals(75, enemyTank.getHealth(), "Enemy tank health should be reduced by 25");
    
    // Verify that the bullet was removed
    assertTrue(game.getBullets().length == 0 || game.getBullets()[0] == null, 
               "Bullet should have been removed after collision");
    
    // Verify score was updated
    assertEquals(10, game.getScoreBoard().getScore(), "Score should have been incremented by 10");
  }
}