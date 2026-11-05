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
 * Protocol test for the tank game. This test verifies basic runtime wiring
 * and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main game can be instantiated and run without errors.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitialization() {
    // Verify that Game can be instantiated without exceptions
    Game game = new Game();
    assertNotNull("Game should be instantiated successfully", game);
  }

  /**
   * Tests the basic collision detection rule between player and enemy tanks.
   * This verifies one small core rule.
   */
  @Test
  public void testPlayerEnemyCollision() {
    // Create a game instance
    Game game = new Game();
    
    // Get the player tank
    Tank player = game.getPlayer(); 
    
    // Create an enemy tank at the same position as player
    Tank enemy = new Tank(player.getX(), player.getY());
    
    // Manually trigger collision detection
    CollisionDetector detector = new CollisionDetector();
    detector.detectCollisions(player, new Tank[]{enemy}, new Bullet[0], game.getMap(), game.getScoreBoard());
    
    // Verify that both tanks have reduced health
    assertEquals("Player health should be reduced by 10", 90, player.getHealth());
    assertEquals("Enemy health should be reduced by 10", 90, enemy.getHealth());
  }
}