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
   * Detects collisions between the player tank, enemy tanks, and bullets.
   *
   * @param player The player tank
   * @param enemies Array of enemy tanks
   * @param bullets Array of bullets
   */
  public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets) {
    // Check player collisions with enemy tanks
    for (Tank enemy : enemies) {
      if (isColliding(player, enemy)) {
        // Handle player-enemy collision
        player.takeDamage(10);
        enemy.takeDamage(10);
      }
    }
    
    // Check player bullets with enemy tanks
    for (Bullet bullet : bullets) {
      // Only check bullets fired by player (for simplicity, assume first tank is player)
      if (bullet != null && isColliding(bullet, enemies)) {
        // Handle bullet-enemy collision
        // In a real implementation, we would remove the bullet and damage the enemy
      }
    }
    
    // Check enemy bullets with player
    // This is a simplified version - in a real implementation,
    // you would have a separate mechanism to track which bullets belong to which tank
  }
  
  /**
   * Checks if two tanks are colliding.
   *
   * @param tank1 First tank
   * @param tank2 Second tank
   * @return true if tanks are colliding, false otherwise
   */
  private boolean isColliding(Tank tank1, Tank tank2) {
    // Simplified collision detection: tanks are represented as points
    // In a real implementation, this might be more sophisticated
    return tank1.getX() == tank2.getX() && tank1.getY() == tank2.getY();
  }
  
  /**
   * Checks if a bullet is colliding with any of the given tanks.
   *
   * @param bullet The bullet to check
   * @param tanks Array of tanks to check against
   * @return true if bullet collides with any tank, false otherwise
   */
  private boolean isColliding(Bullet bullet, Tank[] tanks) {
    for (Tank tank : tanks) {
      if (isColliding(bullet, tank)) {
        return true;
      }
    }
    return false;
  }
  
  /**
   * Checks if a bullet and a tank are colliding.
   *
   * @param bullet The bullet
   * @param tank The tank
   * @return true if bullet and tank are colliding, false otherwise
   */
  private boolean isColliding(Bullet bullet, Tank tank) {
    // Simplified collision detection: bullet and tank represented as points
    return bullet.getX() == tank.getX() && bullet.getY() == tank.getY();
  }
}