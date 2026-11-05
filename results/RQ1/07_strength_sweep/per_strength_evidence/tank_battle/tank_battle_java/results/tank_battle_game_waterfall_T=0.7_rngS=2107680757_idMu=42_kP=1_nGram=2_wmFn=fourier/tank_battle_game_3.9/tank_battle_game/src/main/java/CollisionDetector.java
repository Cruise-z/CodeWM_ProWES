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
   * Detects collisions between tanks, bullets, and map boundaries.
   *
   * @param player the player's tank
   * @param enemies array of enemy tanks
   * @param bullets array of bullets
   * @param map the game map
   */
  public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
    // Check player collisions with map boundaries
    checkBoundaryCollision(player, map);
    
    // Check enemy collisions with map boundaries
    for (Tank enemy : enemies) {
      checkBoundaryCollision(enemy, map);
    }
    
    // Check bullet collisions with map boundaries
    for (Bullet bullet : bullets) {
      if (bullet != null) {
        checkBoundaryCollision(bullet, map);
      }
    }
    
    // Check player collisions with enemies
    for (Tank enemy : enemies) {
      if (enemy != null && player != null && isColliding(player, enemy)) {
        // Handle player-enemy collision
        player.setHealth(player.getHealth() - 10);
        enemy.setHealth(enemy.getHealth() - 10);
      }
    }
    
    // Check bullet collisions with enemies
    for (int i = 0; i < bullets.length; i++) {
      Bullet bullet = bullets[i];
      if (bullet != null) {
        for (int j = 0; j < enemies.length; j++) {
          Tank enemy = enemies[j];
          if (enemy != null && isColliding(bullet, enemy)) {
            // Handle bullet-enemy collision
            enemy.setHealth(enemy.getHealth() - 20);
            // Remove the bullet from the array
            bullets[i] = null;
            break;
          }
        }
      }
    }
  }
  
  /**
   * Checks if a game entity collides with map boundaries.
   *
   * @param entity the game entity to check
   * @param map the game map
   */
  private void checkBoundaryCollision(Tank entity, Map map) {
    Rectangle boundaries = map.getBoundaries();
    if (entity.getX() < boundaries.x || 
        entity.getY() < boundaries.y || 
        entity.getX() > boundaries.x + boundaries.width || 
        entity.getY() > boundaries.y + boundaries.height) {
      // Handle boundary collision (e.g., destroy tank or bounce back)
      entity.setHealth(0);
    }
  }
  
  /**
   * Checks if a bullet collides with map boundaries.
   *
   * @param bullet the bullet to check
   * @param map the game map
   */
  private void checkBoundaryCollision(Bullet bullet, Map map) {
    Rectangle boundaries = map.getBoundaries();
    if (bullet.getY() < boundaries.y || 
        bullet.getY() > boundaries.y + boundaries.height) {
      // Handle boundary collision (e.g., remove bullet)
      // Note: We don't modify the bullet directly here, 
      // but this could be handled in the calling method
    }
  }
  
  /**
   * Checks if two game entities are colliding.
   *
   * @param entity1 first game entity
   * @param entity2 second game entity
   * @return true if entities are colliding, false otherwise
   */
  private boolean isColliding(Tank entity1, Tank entity2) {
    // Simple circle collision detection
    int distanceX = entity1.getX() - entity2.getX();
    int distanceY = entity1.getY() - entity2.getY();
    int distanceSquared = distanceX * distanceX + distanceY * distanceY;
    
    // Assume both entities have a radius of 20 for collision detection
    int collisionRadius = 20;
    return distanceSquared <= (collisionRadius * collisionRadius);
  }
  
  /**
   * Checks if a bullet and a tank are colliding.
   *
   * @param bullet the bullet to check
   * @param tank the tank to check
   * @return true if bullet and tank are colliding, false otherwise
   */
  private boolean isColliding(Bullet bullet, Tank tank) {
    // Simple circle collision detection
    int distanceX = bullet.getX() - tank.getX();
    int distanceY = bullet.getY() - tank.getY();
    int distanceSquared = distanceX * distanceX + distanceY * distanceY;
    
    // Assume bullet has a radius of 5 and tank has a radius of 20
    int collisionRadius = 25; // Sum of bullet and tank radii
    return distanceSquared <= (collisionRadius * collisionRadius);
  }
}