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
    // Check collisions between player and enemies
    for (Tank enemy : enemies) {
      if (isColliding(player, enemy)) {
        // Handle player-enemy collision
        player.setHealth(player.getHealth() - 10);
        enemy.setHealth(enemy.getHealth() - 10);
      }
    }

    // Check collisions between bullets and tanks
    for (Bullet bullet : bullets) {
      if (bullet == null) {
        continue;
      }
      
      // Check collision with player
      if (isColliding(bullet, player)) {
        player.setHealth(player.getHealth() - 10);
        // Remove the bullet
        // Note: This is a simplified implementation
        // In a full implementation, you'd want to properly remove the bullet
        continue;
      }
      
      // Check collision with enemies
      for (Tank enemy : enemies) {
        if (isColliding(bullet, enemy)) {
          enemy.setHealth(enemy.getHealth() - 10);
          // Remove the bullet
          // Note: This is a simplified implementation
          // In a full implementation, you'd want to properly remove the bullet
          break;
        }
      }
    }

    // Check collisions between bullets and map boundaries
    for (Bullet bullet : bullets) {
      if (bullet == null) {
        continue;
      }
      
      Rectangle bulletBounds = new Rectangle(
          bullet.getX(), 
          bullet.getY(), 
          bullet.getSize(), 
          bullet.getSize()
      );
      
      if (!map.getBoundaries().contains(bulletBounds)) {
        // Handle bullet out of bounds
        // Note: This is a simplified implementation
        // In a full implementation, you'd want to properly remove the bullet
      }
    }
  }

  /**
   * Checks if two game objects are colliding.
   *
   * @param obj1 first game object
   * @param obj2 second game object
   * @return true if objects are colliding, false otherwise
   */
  private boolean isColliding(GameObject obj1, GameObject obj2) {
    Rectangle rect1 = obj1.getBounds();
    Rectangle rect2 = obj2.getBounds();
    return rect1.intersects(rect2);
  }
}