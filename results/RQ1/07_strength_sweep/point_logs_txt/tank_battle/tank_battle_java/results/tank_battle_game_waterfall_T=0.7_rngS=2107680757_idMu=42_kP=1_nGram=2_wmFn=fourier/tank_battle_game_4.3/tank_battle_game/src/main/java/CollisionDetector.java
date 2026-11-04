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
    checkTankCollision(player, enemies);
    
    // Check bullet collisions with tanks
    checkBulletTankCollisions(bullets, enemies, player);
  }
  
  /**
   * Checks if a tank is colliding with map boundaries.
   *
   * @param tank the tank to check
   * @param map the game map
   */
  private void checkBoundaryCollision(Tank tank, Map map) {
    int tankX = tank.getX();
    int tankY = tank.getY();
    
    if (!map.isWithinBoundaries(tankX, tankY)) {
      // Handle boundary collision (e.g., stop movement, reduce health)
      tank.setHealth(tank.getHealth() - 10);
    }
  }
  
  /**
   * Checks if a bullet is colliding with map boundaries.
   *
   * @param bullet the bullet to check
   * @param map the game map
   */
  private void checkBoundaryCollision(Bullet bullet, Map map) {
    int bulletX = bullet.getX();
    int bulletY = bullet.getY();
    
    if (!map.isWithinBoundaries(bulletX, bulletY)) {
      // Handle boundary collision (e.g., remove bullet)
      // This is a simplified approach - in a real implementation,
      // you might want to remove the bullet from the array
    }
  }
  
  /**
   * Checks for collisions between the player and enemy tanks.
   *
   * @param player the player tank
   * @param enemies array of enemy tanks
   */
  private void checkTankCollision(Tank player, Tank[] enemies) {
    int playerX = player.getX();
    int playerY = player.getY();
    
    for (Tank enemy : enemies) {
      int enemyX = enemy.getX();
      int enemyY = enemy.getY();
      
      // Simple distance-based collision detection
      int dx = playerX - enemyX;
      int dy = playerY - enemyY;
      int distanceSquared = dx * dx + dy * dy;
      
      // Assume tank collision radius is 20 units
      int collisionRadius = 20;
      if (distanceSquared < collisionRadius * collisionRadius) {
        // Handle tank collision (e.g., reduce health)
        player.setHealth(player.getHealth() - 10);
        enemy.setHealth(enemy.getHealth() - 10);
      }
    }
  }
  
  /**
   * Checks for collisions between bullets and tanks.
   *
   * @param bullets array of bullets
   * @param enemies array of enemy tanks
   * @param player the player tank
   */
  private void checkBulletTankCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
    for (Bullet bullet : bullets) {
      if (bullet == null) continue;
      
      int bulletX = bullet.getX();
      int bulletY = bullet.getY();
      
      // Check collision with player tank
      int playerX = player.getX();
      int playerY = player.getY();
      
      int dx = bulletX - playerX;
      int dy = bulletY - playerY;
      int distanceSquared = dx * dx + dy * dy;
      
      // Assume bullet-tank collision radius is 15 units
      int collisionRadius = 15;
      if (distanceSquared < collisionRadius * collisionRadius) {
        // Handle bullet-player collision (e.g., reduce health)
        player.setHealth(player.getHealth() - 20);
        // Remove the bullet from the array (simplified)
        // In practice, you would need to manage the bullet array differently
      }
      
      // Check collision with enemy tanks
      for (Tank enemy : enemies) {
        int enemyX = enemy.getX();
        int enemyY = enemy.getY();
        
        dx = bulletX - enemyX;
        dy = bulletY - enemyY;
        distanceSquared = dx * dx + dy * dy;
        
        if (distanceSquared < collisionRadius * collisionRadius) {
          // Handle bullet-enemy collision (e.g., reduce health)
          enemy.setHealth(enemy.getHealth() - 20);
          // Remove the bullet from the array (simplified)
        }
      }
    }
  }
}