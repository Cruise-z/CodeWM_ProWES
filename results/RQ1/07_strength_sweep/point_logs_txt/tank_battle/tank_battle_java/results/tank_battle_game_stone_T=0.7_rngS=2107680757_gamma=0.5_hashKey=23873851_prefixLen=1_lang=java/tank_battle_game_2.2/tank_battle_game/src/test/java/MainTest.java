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

package com.example;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main entry point can be invoked without throwing exceptions.
   */
  @Test
  public void testMainEntry() {
    // This test ensures the runtime entry point works correctly
    // No assertions needed as we're just verifying no exceptions are thrown
    Main.main(new String[]{});
  }

  /**
   * Tests the basic game orchestration and core rule functionality.
   * Specifically tests the collision detection between a bullet and a tank.
   */
  @Test
  public void testCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Verify game components are initialized
    assertNotNull(game.getPlayer());
    assertNotNull(game.getEnemies());
    assertNotNull(game.getBullets());
    assertNotNull(game.getMap());
    assertNotNull(game.getCollisionDetector());
    assertNotNull(game.getScoreBoard());
    
    // Verify initial state
    assertEquals(100, game.getPlayer().getHealth());
    assertEquals(2, game.getEnemies().length);
    assertEquals(0, game.getBullets().length);
    
    // Fire a bullet from the player
    Bullet bullet = game.getPlayer().fire();
    assertNotNull(bullet);
    
    // Add the bullet to the game
    Bullet[] newBullets = new Bullet[game.getBullets().length + 1];
    System.arraycopy(game.getBullets(), 0, newBullets, 0, game.getBullets().length);
    newBullets[game.getBullets().length] = bullet;
    game.setBullets(newBullets);
    
    // Move the bullet
    bullet.move();
    
    // Run collision detection
    game.getCollisionDetector().detectCollisions(game);
    
    // Verify the bullet was removed after collision (in this simple case)
    // Note: In a more complex scenario, this would need more detailed verification
    assertTrue("Should have detected collision and removed bullet", 
        game.getBullets().length == 0 || game.getBullets()[0] == null);
    
    // Verify score was updated
    assertEquals(10, game.getScoreBoard().getScore());
  }
}