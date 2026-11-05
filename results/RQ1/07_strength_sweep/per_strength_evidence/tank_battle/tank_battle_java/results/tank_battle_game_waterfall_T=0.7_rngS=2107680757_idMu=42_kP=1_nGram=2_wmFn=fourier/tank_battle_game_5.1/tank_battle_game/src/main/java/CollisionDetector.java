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
    // Check player collisions with enemies
    for (Tank enemy : enemies) {
      if (isColliding(player, enemy)) {
        // Handle player-enemy collision
        player.setHealth(player.getHealth() - 10);
        enemy.setHealth(enemy.getHealth() - 10);
      }
    }
    
    // Check bullets collisions with enemies
    for (int i = 0; i < bullets.length; i++) {
      Bullet bullet = bullets[i];
      for (Tank enemy : enemies) {
        if (isColliding(bullet, enemy)) {
          // Handle bullet-enemy collision
          enemy.setHealth(enemy.getHealth() - 20);
          // Remove the bullet from the array
          removeBulletAt(bullets, i);
          i--; // Adjust index after removal
          break;
        }
      }
    }
    
    // Check player collisions with map boundaries
    if (!map.getBoundaries().contains(player.getX(), player.getY())) {
      player.setHealth(player.getHealth() - 5);
    }
    
    // Check enemy collisions with map boundaries
    for (Tank enemy : enemies) {
      if (!map.getBoundaries().contains(enemy.getX(), enemy.getY())) {
        enemy.setHealth(enemy.getHealth() - 5);
      }
    }
  }
  
  /**
   * Checks if two game entities are colliding.
   *
   * @param entity1 first game entity
   * @param entity2 second game entity
   * @return true if entities are colliding, false otherwise
   */
  private boolean isColliding(GameEntity entity1, GameEntity entity2) {
    // Simple bounding box collision detection
    return (Math.abs(entity1.getX() - entity2.getX()) < 20) && 
           (Math.abs(entity1.getY() - entity2.getY()) < 20);
  }
  
  /**
   * Removes a bullet from the array at the specified index.
   *
   * @param bullets array of bullets
   * @param index index of bullet to remove
   */
  private void removeBulletAt(Bullet[] bullets, int index) {
    // Shift elements to fill the gap
    for (int i = index; i < bullets.length - 1; i++) {
      bullets[i] = bullets[i + 1];
    }
    // Set last element to null
    bullets[bullets.length - 1] = null;
  }
}