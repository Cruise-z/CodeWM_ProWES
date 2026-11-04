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

import org.junit.Test;

/**
 * Protocol test for the tank game. This test ensures basic runtime wiring
 * and validates one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main game can be instantiated and run without errors.
   * This validates basic runtime wiring.
   */
  @Test
  public void testGameInitialization() {
    // Verify that Game can be instantiated without throwing exceptions
    Game game = new Game();
    assertNotNull("Game should be instantiated successfully", game);
    
    // Verify that all game components are initialized
    assertNotNull("Player tank should be initialized", game.getPlayer());
    assertNotNull("Enemies array should be initialized", game.getEnemies());
    assertNotNull("Bullets array should be initialized", game.getBullets());
    assertNotNull("Map should be initialized", game.getMap());
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
  }

  /**
   * Tests one small core rule: bullet movement after firing.
   * This validates core game logic.
   */
  @Test
  public void testBulletMovementAfterFiring() {
    // Create a game instance
    Game game = new Game();
    
    // Get the player tank
    Tank player = game.getPlayer();
    
    // Fire a bullet from the player
    Bullet bullet = player.fire();
    
    // Verify the bullet was created
    assertNotNull("Bullet should be created when firing", bullet);
    
    // Store initial position
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify the bullet moved correctly (should move right by SPEED)
    assertEquals("Bullet should move right by SPEED", initialX + Bullet.SPEED, bullet.getX());
    assertEquals("Bullet should maintain same Y position", initialY, bullet.getY());
  }
}