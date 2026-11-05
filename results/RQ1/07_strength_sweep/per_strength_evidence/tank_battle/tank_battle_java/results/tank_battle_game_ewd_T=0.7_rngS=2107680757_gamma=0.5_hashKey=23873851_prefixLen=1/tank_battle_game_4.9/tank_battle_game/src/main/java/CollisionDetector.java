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
import java.util.ArrayList;
import java.util.List;

/**
 * CollisionDetector handles collision detection between game entities.
 */
public class CollisionDetector {
  
  /**
   * Detects collisions between tanks, bullets, and map boundaries.
   *
   * @param player the player tank
   * @param enemies array of enemy tanks
   * @param bullets array of bullets
   * @param map the game map
   * @return a list of collision events represented as Object arrays
   */
  public List<Object[]> detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
    List<Object[]> collisions = new ArrayList<>();
    
    // Get map boundaries
    Rectangle mapBoundaries = map.getBoundaries();
    
    // Check collisions between player and bullets (enemy bullets)
    for (Bullet bullet : bullets) {
      if (bullet != null && !bullet.isExpired()) {
        Rectangle bulletBounds = new Rectangle(bullet.getX(), bullet.getY(), 5, 5);
        
        // Check if bullet hits player
        if (bulletBounds.intersects(new Rectangle(player.getX(), player.getY(), 30, 30))) {
          collisions.add(new Object[]{"bullet_hit_player", bullet, player});
        }
        
        // Check if bullet hits any enemy
        for (Tank enemy : enemies) {
          if (enemy != null && enemy.getHealth() > 0) {
            Rectangle enemyBounds = new Rectangle(enemy.getX(), enemy.getY(), 30, 30);
            if (bulletBounds.intersects(enemyBounds)) {
              collisions.add(new Object[]{"bullet_hit_enemy", bullet, enemy});
            }
          }
        }
        
        // Check if bullet hits map boundary
        if (!mapBoundaries.contains(bulletBounds)) {
          collisions.add(new Object[]{"bullet_hit_boundary", bullet});
        }
      }
    }
    
    // Check collisions between enemies and player
    Rectangle playerBounds = new Rectangle(player.getX(), player.getY(), 30, 30);
    for (Tank enemy : enemies) {
      if (enemy != null && enemy.getHealth() > 0) {
        Rectangle enemyBounds = new Rectangle(enemy.getX(), enemy.getY(), 30, 30);
        if (playerBounds.intersects(enemyBounds)) {
          collisions.add(new Object[]{"tank_collision", player, enemy});
        }
      }
    }
    
    return collisions;
  }
}