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
    
    // Check bullets against player and enemies
    for (Bullet bullet : bullets) {
      // Check collision with player
      if (isColliding(player, bullet)) {
        player.takeDamage(5);
        // Remove the bullet since it hit something
        // This would be handled in the game loop
      }
      
      // Check collision with each enemy
      for (Tank enemy : enemies) {
        if (isColliding(enemy, bullet)) {
          enemy.takeDamage(20);
          // Remove the bullet since it hit something
          // This would be handled in the game loop
        }
      }
    }
  }
  
  /**
   * Checks if two game entities are colliding.
   * 
   * @param entity1 First entity
   * @param entity2 Second entity
   * @return true if entities are colliding, false otherwise
   */
  private boolean isColliding(Tank entity1, Tank entity2) {
    // Simple distance-based collision detection
    int dx = entity1.getX() - entity2.getX();
    int dy = entity1.getY() - entity2.getY();
    int distanceSquared = dx * dx + dy * dy;
    
    // Assume tank size is roughly 20x20, so collision when distance < 20
    return distanceSquared < 400; // 20 * 20
  }
  
  /**
   * Checks if a tank and a bullet are colliding.
   * 
   * @param tank The tank entity
   * @param bullet The bullet entity
   * @return true if they are colliding, false otherwise
   */
  private boolean isColliding(Tank tank, Bullet bullet) {
    // Simple distance-based collision detection
    int dx = tank.getX() - bullet.getX();
    int dy = tank.getY() - bullet.getY();
    int distanceSquared = dx * dx + dy * dy;
    
    // Assume tank size is roughly 20x20 and bullet is small, so collision when distance < 15
    return distanceSquared < 225; // 15 * 15
  }
}