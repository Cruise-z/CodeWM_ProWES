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
   * @param player the player tank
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
    
    // Check bullet collisions with player
    for (int i = 0; i < bullets.length; i++) {
      Bullet bullet = bullets[i];
      if (bullet != null && player != null && isColliding(bullet, player)) {
        // Handle bullet-player collision
        player.setHealth(player.getHealth() - 15);
        // Remove the bullet from the array
        bullets[i] = null;
      }
    }
  }
  
  /**
   * Checks if a tank or bullet collides with map boundaries.
   *
   * @param entity the entity to check
   * @param map the game map
   */
  private void checkBoundaryCollision(Tank entity, Map map) {
    if (entity != null) {
      int x = entity.getX();
      int y = entity.getY();
      Rectangle boundaries = map.getBoundaries();
      
      // Check if entity is outside of boundaries
      if (x < boundaries.x || x > boundaries.x + boundaries.width ||
          y < boundaries.y || y > boundaries.y + boundaries.height) {
        // Handle boundary collision (e.g., destroy entity or bounce back)
        entity.setHealth(0);
      }
    }
  }
  
  /**
   * Checks if a bullet collides with map boundaries.
   *
   * @param entity the bullet to check
   * @param map the game map
   */
  private void checkBoundaryCollision(Bullet entity, Map map) {
    if (entity != null) {
      int x = entity.getX();
      int y = entity.getY();
      Rectangle boundaries = map.getBoundaries();
      
      // Check if bullet is outside of boundaries
      if (x < boundaries.x || x > boundaries.x + boundaries.width ||
          y < boundaries.y || y > boundaries.y + boundaries.height) {
        // Handle boundary collision (e.g., remove bullet)
        // Note: We can't actually modify the bullet here directly since it's passed by reference,
        // but we can mark it for removal elsewhere
      }
    }
  }
  
  /**
   * Checks if two entities are colliding.
   *
   * @param entity1 first entity
   * @param entity2 second entity
   * @return true if entities are colliding, false otherwise
   */
  private boolean isColliding(Tank entity1, Tank entity2) {
    if (entity1 == null || entity2 == null) {
      return false;
    }
    
    // Simple bounding box collision detection
    int x1 = entity1.getX();
    int y1 = entity1.getY();
    int x2 = entity2.getX();
    int y2 = entity2.getY();
    
    // Assume tank size is 20x20 units for simplicity
    int tankSize = 20;
    
    return (Math.abs(x1 - x2) < tankSize) && (Math.abs(y1 - y2) < tankSize);
  }
  
  /**
   * Checks if a bullet and a tank are colliding.
   *
   * @param bullet the bullet
   * @param tank the tank
   * @return true if they are colliding, false otherwise
   */
  private boolean isColliding(Bullet bullet, Tank tank) {
    if (bullet == null || tank == null) {
      return false;
    }
    
    // Simple bounding box collision detection
    int bulletX = bullet.getX();
    int bulletY = bullet.getY();
    int tankX = tank.getX();
    int tankY = tank.getY();
    
    // Assume bullet size is 5x5 units and tank size is 20x20 units
    int bulletSize = 5;
    int tankSize = 20;
    
    return (Math.abs(bulletX - tankX) < (bulletSize + tankSize) / 2) && 
           (Math.abs(bulletY - tankY) < (bulletSize + tankSize) / 2);
  }
}