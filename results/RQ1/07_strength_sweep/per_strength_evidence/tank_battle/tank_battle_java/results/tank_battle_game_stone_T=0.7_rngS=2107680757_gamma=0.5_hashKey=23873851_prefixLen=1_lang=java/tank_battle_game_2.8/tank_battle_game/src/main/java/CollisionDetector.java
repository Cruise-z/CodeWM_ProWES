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
   * Detects collisions between player tanks, enemy tanks, bullets, and the map boundaries.
   *
   * @param player the player tank
   * @param enemies array of enemy tanks
   * @param bullets array of bullets
   * @param map the game map
   */
  public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
    // Check collisions between player and enemy tanks
    for (Tank enemy : enemies) {
      if (isColliding(player, enemy)) {
        // Handle player-enemy collision
        player.reduceHealth(10);
        enemy.reduceHealth(10);
      }
    }
    
    // Check collisions between bullets and tanks
    for (Bullet bullet : bullets) {
      if (bullet == null) {
        continue;
      }
      
      // Check collision with player
      if (isColliding(bullet, player)) {
        player.reduceHealth(20);
        // Remove the bullet
        // Note: This is a simplified implementation
        // In a real implementation, we'd want to properly remove the bullet
        // from the bullets array
        continue;
      }
      
      // Check collision with enemies
      for (Tank enemy : enemies) {
        if (isColliding(bullet, enemy)) {
          enemy.reduceHealth(30);
          // Remove the bullet
          // Note: This is a simplified implementation
          // In a real implementation, we'd want to properly remove the bullet
          // from the bullets array
          break;
        }
      }
    }
    
    // Check if bullets go out of bounds
    for (Bullet bullet : bullets) {
      if (bullet == null) {
        continue;
      }
      
      if (!map.isWithinBounds(bullet.getX(), bullet.getY())) {
        // Handle bullet out of bounds
        // Note: This is a simplified implementation
        // In a real implementation, we'd want to properly remove the bullet
        // from the bullets array
      }
    }
  }
  
  /**
   * Checks if two game entities are colliding.
   *
   * @param entity1 first entity
   * @param entity2 second entity
   * @return true if entities are colliding, false otherwise
   */
  private boolean isColliding(GameEntity entity1, GameEntity entity2) {
    // Simplified collision detection using distance between centers
    int x1 = entity1.getX();
    int y1 = entity1.getY();
    int x2 = entity2.getX();
    int y2 = entity2.getY();
    
    // Assuming a fixed size for collision detection (e.g., 20x20)
    int collisionRadius = 20;
    
    // Calculate distance squared between centers
    int dx = x1 - x2;
    int dy = y1 - y2;
    int distanceSquared = dx * dx + dy * dy;
    
    // Compare with radius squared
    return distanceSquared <= (collisionRadius * collisionRadius);
  }
}