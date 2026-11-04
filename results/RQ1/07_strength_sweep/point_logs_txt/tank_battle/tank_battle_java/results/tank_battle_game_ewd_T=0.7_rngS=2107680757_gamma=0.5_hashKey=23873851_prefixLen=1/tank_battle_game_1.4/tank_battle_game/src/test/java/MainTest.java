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

import org.junit.Test;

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
  public void testGameInitializationAndRun() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull("Player tank should not be null", game.getPlayer());
    assertNotNull("Enemies array should not be null", game.getEnemies());
    assertNotNull("Map should not be null", game.getMap());
    assertNotNull("Collision detector should not be null", game.getCollisionDetector());
    assertNotNull("Score board should not be null", game.getScoreBoard());
    
    // Verify initial state
    assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
    assertEquals("Number of enemies should be 3", 3, game.getEnemies().length);
    
    // Run the game once to verify no exceptions
    game.run();
  }

  /**
   * Tests a small core rule: bullet movement and collision detection.
   * This verifies the core game logic works correctly.
   */
  @Test
  public void testBulletMovementAndSimpleCollision() {
    // Create a new game instance
    Game game = new Game();
    
    // Fire a bullet from the player
    Bullet playerBullet = game.getPlayer().fire();
    assertNotNull("Bullet should be fired", playerBullet);
    
    // Add bullet to game
    game.addBullet(playerBullet);
    
    // Move all bullets once
    game.moveAllBullets();
    
    // Verify bullet moved
    assertEquals("Bullet should have moved up", -10, playerBullet.getY());
    
    // Run collision detection
    game.getCollisionDetector().detectCollisions(game);
    
    // Verify score was updated
    assertEquals("Score should have been updated", 10, game.getScoreBoard().getScore());
  }
}