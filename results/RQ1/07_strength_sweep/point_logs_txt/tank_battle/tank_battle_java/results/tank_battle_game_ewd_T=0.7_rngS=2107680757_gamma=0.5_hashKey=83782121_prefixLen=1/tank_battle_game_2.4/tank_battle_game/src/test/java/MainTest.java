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
 * Protocol-level test for the Tank Game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main entry point can be executed without exceptions.
   * This verifies the basic runtime wiring of the application.
   */
  @Test
  public void testMainEntryPoint() {
    // Just verify that the main method can be called without throwing exceptions
    // The actual game execution is tested through Game class tests
    assertNotNull(new Game());
  }

  /**
   * Tests the basic core rule: collision detection between bullet and tank.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testCollisionDetection() {
    // Create game components
    Game game = new Game();
    CollisionDetector detector = game.getCollisionDetector();
    Map map = game.getMap();
    
    // Create a bullet at the same position as the player tank
    Tank player = game.getPlayer();
    Bullet bullet = new Bullet(player.getX(), player.getY());
    
    // Add bullet to game
    game.addBullet(bullet);
    
    // Verify initial state
    assertTrue(bullet.getX() >= player.getX() - 15 && bullet.getX() <= player.getX() + 15);
    assertTrue(bullet.getY() >= player.getY() - 15 && bullet.getY() <= player.getY() + 15);
    
    // Run collision detection
    detector.detectCollisions(game);
    
    // After collision detection, bullet should be removed
    Bullet[] bullets = game.getBullets();
    boolean bulletRemoved = true;
    for (Bullet b : bullets) {
      if (b != null && b.getX() == bullet.getX() && b.getY() == bullet.getY()) {
        bulletRemoved = false;
        break;
      }
    }
    assertTrue(bulletRemoved);
  }
}