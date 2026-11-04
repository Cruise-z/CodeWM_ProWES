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

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main entry point can be invoked without exceptions.
   * This verifies the basic runtime wiring of the application.
   */
  @Test
  public void testMainEntryPoint() {
    // Just ensure the main method doesn't throw an exception
    assertDoesNotThrow(() -> Main.main(new String[]{}));
  }

  /**
   * Tests a small core rule: collision detection between bullet and tank.
   * Verifies that when a bullet hits a tank, the tank's health decreases.
   */
  @Test
  public void testCollisionDetection() {
    // Create a simple game setup
    Game game = new Game();
    
    // Get the player tank
    Tank player = game.getPlayer();
    
    // Store initial health
    int initialHealth = player.getHealth();
    
    // Create a bullet at the same position as the player (collision)
    Bullet bullet = new Bullet(player.getX(), player.getY());
    
    // Add the bullet to the game
    game.addBullet(bullet);
    
    // Manually call collision detection
    CollisionDetector detector = game.getCollisionDetector();
    detector.detectCollisions(game);
    
    // Verify that the player's health decreased
    int finalHealth = player.getHealth();
    assertEquals(initialHealth - 10, finalHealth, "Player health should decrease by 10 on collision");
  }
}