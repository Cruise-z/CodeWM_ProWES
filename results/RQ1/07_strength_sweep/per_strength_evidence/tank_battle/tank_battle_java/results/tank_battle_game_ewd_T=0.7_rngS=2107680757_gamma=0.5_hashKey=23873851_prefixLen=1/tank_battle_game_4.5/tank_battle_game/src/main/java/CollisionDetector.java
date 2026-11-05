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
 * CollisionDetector provides methods for detecting collisions between game entities.
 */
public class CollisionDetector {
  
  /**
   * Detects collisions between tanks, bullets, and the map boundaries.
   *
   * @param player the player tank
   * @param enemies array of enemy tanks
   * @param bullets array of bullets
   * @param map the game map
   * @return a list of objects involved in collisions
   */
  public List<Object> detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
    List<Object> collisions = new ArrayList<>();
    
    // Check collisions between player and enemies
    for (Tank enemy : enemies) {
      if (enemy != null && isColliding(player, enemy)) {
        collisions.add(player);
        collisions.add(enemy);
      }
    }
    
    // Check collisions between bullets and enemies
    for (Bullet bullet : bullets) {
      if (bullet != null) {
        for (Tank enemy : enemies) {
          if (enemy != null && isColliding(bullet, enemy)) {
            collisions.add(bullet);
            collisions.add(enemy);
          }
        }
      }
    }
    
    // Check collisions between bullets and map boundaries
    for (Bullet bullet : bullets) {
      if (bullet != null && isOutOfBounds(bullet, map)) {
        collisions.add(bullet);
      }
    }
    
    return collisions;
  }
  
  /**
   * Checks if two game entities are colliding.
   *
   * @param entity1 first entity
   * @param entity2 second entity
   * @return true if entities are colliding, false otherwise
   */
  private boolean isColliding(GameEntity entity1, GameEntity entity2) {
    Rectangle rect1 = new Rectangle(entity1.getX(), entity1.getY(), 
                                    entity1.getSize(), entity1.getSize());
    Rectangle rect2 = new Rectangle(entity2.getX(), entity2.getY(), 
                                    entity2.getSize(), entity2.getSize());
    return rect1.intersects(rect2);
  }
  
  /**
   * Checks if a bullet is out of map boundaries.
   *
   * @param bullet the bullet to check
   * @param map the game map
   * @return true if bullet is out of bounds, false otherwise
   */
  private boolean isOutOfBounds(Bullet bullet, Map map) {
    Rectangle boundaries = map.getBoundaries();
    return bullet.getX() < boundaries.x || 
           bullet.getX() > boundaries.x + boundaries.width ||
           bullet.getY() < boundaries.y || 
           bullet.getY() > boundaries.y + boundaries.height;
  }
}