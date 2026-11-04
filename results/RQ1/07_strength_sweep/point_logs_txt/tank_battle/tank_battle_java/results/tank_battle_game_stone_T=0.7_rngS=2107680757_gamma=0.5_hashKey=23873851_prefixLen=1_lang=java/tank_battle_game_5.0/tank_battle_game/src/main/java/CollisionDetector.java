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

import java.awt.Rectangle;

/**
 * CollisionDetector class handles collision detection between game entities.
 */
public class CollisionDetector {

  /**
   * Detects collisions between tanks, bullets, and map boundaries.
   *
   * @param player   the player tank
   * @param enemies  array of enemy tanks
   * @param bullets  array of bullets
   * @param map      the game map
   */
  public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
    // Check collisions between bullets and map boundaries
    for (int i = 0; i < bullets.length; i++) {
      Bullet bullet = bullets[i];
      if (bullet != null) {
        Rectangle bulletBounds = new Rectangle(bullet.getX(), bullet.getY(), bullet.getSize(), bullet.getSize());
        if (!map.getBoundaries().contains(bulletBounds)) {
          // Remove bullet if it goes out of bounds
          bullets[i] = null;
        }
      }
    }

    // Check collisions between player tank and enemy tanks
    Rectangle playerBounds = new Rectangle(player.getX(), player.getY(), 30, 30);
    for (Tank enemy : enemies) {
      Rectangle enemyBounds = new Rectangle(enemy.getX(), enemy.getY(), 30, 30);
      if (playerBounds.intersects(enemyBounds)) {
        // Handle collision between player and enemy
        player.setHealth(player.getHealth() - 10);
        enemy.setHealth(enemy.getHealth() - 10);
      }
    }

    // Check collisions between bullets and tanks
    for (int i = 0; i < bullets.length; i++) {
      Bullet bullet = bullets[i];
      if (bullet != null) {
        Rectangle bulletBounds = new Rectangle(bullet.getX(), bullet.getY(), bullet.getSize(), bullet.getSize());
        
        // Check collision with player
        if (playerBounds.intersects(bulletBounds)) {
          player.setHealth(player.getHealth() - 10);
          bullets[i] = null; // Remove the bullet
        }
        
        // Check collision with enemies
        for (Tank enemy : enemies) {
          Rectangle enemyBounds = new Rectangle(enemy.getX(), enemy.getY(), 30, 30);
          if (enemyBounds.intersects(bulletBounds)) {
            enemy.setHealth(enemy.getHealth() - 10);
            bullets[i] = null; // Remove the bullet
            break; // No need to check other enemies once hit
          }
        }
      }
    }
  }
}