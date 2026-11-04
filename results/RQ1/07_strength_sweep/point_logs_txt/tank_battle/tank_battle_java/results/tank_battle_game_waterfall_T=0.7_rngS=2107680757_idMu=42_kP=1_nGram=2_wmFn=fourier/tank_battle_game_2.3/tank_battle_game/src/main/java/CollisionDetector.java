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
   * @param player   the player tank
   * @param enemies  array of enemy tanks
   * @param bullets  array of bullets
   * @param map      the game map
   */
  public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
    // Check collision between player and map boundaries
    checkMapBoundaryCollision(player, map);
    
    // Check collision between enemies and map boundaries
    for (Tank enemy : enemies) {
      checkMapBoundaryCollision(enemy, map);
    }
    
    // Check collision between bullets and map boundaries
    for (int i = 0; i < bullets.length; i++) {
      if (checkMapBoundaryCollision(bullets[i], map)) {
        // Remove bullet if it hits boundary
        removeBullet(bullets, i);
        i--; // Adjust index after removal
      }
    }
    
    // Check collision between player and enemies
    for (Tank enemy : enemies) {
      if (checkTankCollision(player, enemy)) {
        // Handle player-enemy collision
        handleTankCollision(player, enemy);
      }
    }
    
    // Check collision between bullets and enemies
    for (int i = 0; i < bullets.length; i++) {
      for (Tank enemy : enemies) {
        if (checkBulletTankCollision(bullets[i], enemy)) {
          // Handle bullet-enemy collision
          handleBulletTankCollision(bullets, i, enemy);
          i--; // Adjust index after removal
          break; // Break inner loop as bullet is destroyed
        }
      }
    }
    
    // Check collision between bullets and player
    for (int i = 0; i < bullets.length; i++) {
      if (checkBulletTankCollision(bullets[i], player)) {
        // Handle bullet-player collision
        handleBulletTankCollision(bullets, i, player);
        i--; // Adjust index after removal
      }
    }
  }
  
  /**
   * Checks if a tank collides with map boundaries.
   *
   * @param tank the tank to check
   * @param map  the game map
   * @return true if collision occurs, false otherwise
   */
  private boolean checkMapBoundaryCollision(Tank tank, Map map) {
    Rectangle boundaries = map.getBoundaries();
    int tankX = tank.getX();
    int tankY = tank.getY();
    int tankWidth = tank.getWidth();
    int tankHeight = tank.getHeight();
    
    // Check if tank is outside map boundaries
    if (tankX < boundaries.x || 
        tankY < boundaries.y || 
        tankX + tankWidth > boundaries.x + boundaries.width || 
        tankY + tankHeight > boundaries.y + boundaries.height) {
      return true;
    }
    
    return false;
  }
  
  /**
   * Checks if a bullet collides with map boundaries.
   *
   * @param bullet the bullet to check
   * @param map    the game map
   * @return true if collision occurs, false otherwise
   */
  private boolean checkMapBoundaryCollision(Bullet bullet, Map map) {
    Rectangle boundaries = map.getBoundaries();
    int bulletX = bullet.getX();
    int bulletY = bullet.getY();
    int bulletWidth = bullet.getWidth();
    int bulletHeight = bullet.getHeight();
    
    // Check if bullet is outside map boundaries
    if (bulletX < boundaries.x || 
        bulletY < boundaries.y || 
        bulletX + bulletWidth > boundaries.x + boundaries.width || 
        bulletY + bulletHeight > boundaries.y + boundaries.height) {
      return true;
    }
    
    return false;
  }
  
  /**
   * Checks if two tanks collide.
   *
   * @param tank1 first tank
   * @param tank2 second tank
   * @return true if collision occurs, false otherwise
   */
  private boolean checkTankCollision(Tank tank1, Tank tank2) {
    int x1 = tank1.getX();
    int y1 = tank1.getY();
    int width1 = tank1.getWidth();
    int height1 = tank1.getHeight();
    
    int x2 = tank2.getX();
    int y2 = tank2.getY();
    int width2 = tank2.getWidth();
    int height2 = tank2.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return x1 < x2 + width2 &&
           x1 + width1 > x2 &&
           y1 < y2 + height2 &&
           y1 + height1 > y2;
  }
  
  /**
   * Checks if a bullet and a tank collide.
   *
   * @param bullet the bullet
   * @param tank   the tank
   * @return true if collision occurs, false otherwise
   */
  private boolean checkBulletTankCollision(Bullet bullet, Tank tank) {
    int bulletX = bullet.getX();
    int bulletY = bullet.getY();
    int bulletWidth = bullet.getWidth();
    int bulletHeight = bullet.getHeight();
    
    int tankX = tank.getX();
    int tankY = tank.getY();
    int tankWidth = tank.getWidth();
    int tankHeight = tank.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return bulletX < tankX + tankWidth &&
           bulletX + bulletWidth > tankX &&
           bulletY < tankY + tankHeight &&
           bulletY + bulletHeight > tankY;
  }
  
  /**
   * Handles collision between two tanks.
   *
   * @param tank1 first tank
   * @param tank2 second tank
   */
  private void handleTankCollision(Tank tank1, Tank tank2) {
    // Decrease health of both tanks
    tank1.setHealth(tank1.getHealth() - 10);
    tank2.setHealth(tank2.getHealth() - 10);
  }
  
  /**
   * Handles collision between a bullet and a tank.
   *
   * @param bullets array of bullets
   * @param index   index of the bullet that collided
   * @param tank    the tank that was hit
   */
  private void handleBulletTankCollision(Bullet[] bullets, int index, Tank tank) {
    // Decrease tank health
    tank.setHealth(tank.getHealth() - 20);
    
    // Remove the bullet from the array
    removeBullet(bullets, index);
  }
  
  /**
   * Removes a bullet from the array at the specified index.
   *
   * @param bullets array of bullets
   * @param index   index of the bullet to remove
   */
  private void removeBullet(Bullet[] bullets, int index) {
    // Shift elements to fill the gap
    for (int i = index; i < bullets.length - 1; i++) {
      bullets[i] = bullets[i + 1];
    }
    // Set last element to null
    bullets[bullets.length - 1] = null;
  }
}