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
 * CollisionDetector class is responsible for detecting collisions between game entities.
 */
public class CollisionDetector {
  
  /**
   * Detects collisions between bullets and tanks (both player and enemies).
   * 
   * @param bullets array of bullets in the game
   * @param enemies array of enemy tanks
   * @param player the player tank
   * @param map the game map
   * @return boolean array indicating which bullets have collided
   */
  public boolean[] detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
    // Initialize result array with same length as bullets
    boolean[] collisions = new boolean[bullets.length];
    
    // Get map boundaries
    Rectangle mapBounds = map.getBoundaries();
    
    // Check each bullet for collisions
    for (int i = 0; i < bullets.length; i++) {
      Bullet bullet = bullets[i];
      
      // Skip null bullets
      if (bullet == null) {
        collisions[i] = false;
        continue;
      }
      
      // Create a rectangle representing the bullet's position
      Rectangle bulletBounds = new Rectangle(bullet.getX(), bullet.getY(), 5, 5);
      
      // Check collision with map boundaries (bullet goes out of bounds)
      if (!mapBounds.contains(bulletBounds)) {
        collisions[i] = true;
        continue;
      }
      
      // Check collision with player tank
      Rectangle playerBounds = new Rectangle(player.getX(), player.getY(), 30, 30);
      if (bulletBounds.intersects(playerBounds)) {
        collisions[i] = true;
        continue;
      }
      
      // Check collision with enemy tanks
      for (Tank enemy : enemies) {
        Rectangle enemyBounds = new Rectangle(enemy.getX(), enemy.getY(), 30, 30);
        if (bulletBounds.intersects(enemyBounds)) {
          collisions[i] = true;
          break;
        }
      }
      
      // If no collision detected, set to false
      if (!collisions[i]) {
        collisions[i] = false;
      }
    }
    
    return collisions;
  }
}