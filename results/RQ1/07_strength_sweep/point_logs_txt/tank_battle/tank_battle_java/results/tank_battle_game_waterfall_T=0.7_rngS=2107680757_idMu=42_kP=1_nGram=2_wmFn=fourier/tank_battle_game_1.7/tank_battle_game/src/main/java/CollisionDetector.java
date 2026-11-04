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

/**
 * CollisionDetector class handles collision detection between game entities.
 */
public class CollisionDetector {
  
  /**
   * Detects collisions between bullets, tanks, and map boundaries.
   *
   * @param bullets the array of bullets in the game
   * @param enemies the array of enemy tanks
   * @param player  the player tank
   * @param map     the game map
   */
  public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
    // Check bullet-enemy collisions
    for (int i = 0; i < bullets.length; i++) {
      Bullet bullet = bullets[i];
      for (Tank enemy : enemies) {
        if (isColliding(bullet, enemy)) {
          // Handle collision: remove bullet and reduce enemy health
          // This is a simplified implementation
          break;
        }
      }
    }
    
    // Check bullet-player collisions
    for (int i = 0; i < bullets.length; i++) {
      Bullet bullet = bullets[i];
      if (isColliding(bullet, player)) {
        // Handle collision: remove bullet and reduce player health
        // This is a simplified implementation
        break;
      }
    }
    
    // Check tank-map boundary collisions
    for (Tank tank : enemies) {
      if (isColliding(tank, map)) {
        // Handle boundary collision: prevent tank from moving outside map
        // This is a simplified implementation
      }
    }
    
    // Check player-map boundary collisions
    if (isColliding(player, map)) {
      // Handle boundary collision: prevent player from moving outside map
      // This is a simplified implementation
    }
  }
  
  /**
   * Checks if two game entities are colliding.
   *
   * @param entity1 the first entity
   * @param entity2 the second entity
   * @return true if the entities are colliding, false otherwise
   */
  private boolean isColliding(GameEntity entity1, GameEntity entity2) {
    return entity1.getX() < entity2.getX() + entity2.getWidth() &&
           entity1.getX() + entity1.getWidth() > entity2.getX() &&
           entity1.getY() < entity2.getY() + entity2.getHeight() &&
           entity1.getY() + entity1.getHeight() > entity2.getY();
  }
  
  /**
   * Checks if a tank is colliding with the map boundaries.
   *
   * @param tank the tank to check
   * @param map  the map to check against
   * @return true if the tank is colliding with map boundaries, false otherwise
   */
  private boolean isColliding(Tank tank, Map map) {
    Rectangle boundaries = map.getBoundaries();
    return tank.getX() < boundaries.x ||
           tank.getX() + tank.getWidth() > boundaries.x + boundaries.width ||
           tank.getY() < boundaries.y ||
           tank.getY() + tank.getHeight() > boundaries.y + boundaries.height;
  }
}