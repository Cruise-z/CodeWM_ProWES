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
 * CollisionDetector handles collision detection between game entities.
 */
public class CollisionDetector {
  
  /**
   * Detects collisions between player tanks, enemy tanks, bullets, and map boundaries.
   *
   * @param player the player tank
   * @param enemies array of enemy tanks
   * @param bullets array of bullets
   * @param map the game map
   * @param scoreBoard the score board to update
   */
  public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map, ScoreBoard scoreBoard) {
    // Check collisions between player and enemy tanks
    for (Tank enemy : enemies) {
      if (enemy != null && player != null) {
        if (isColliding(player, enemy)) {
          player.setHealth(player.getHealth() - 10);
          enemy.setHealth(enemy.getHealth() - 10);
          
          // Check if any tank is destroyed
          if (player.getHealth() <= 0) {
            scoreBoard.updateScore(-100); // Player destroyed
          }
          if (enemy.getHealth() <= 0) {
            scoreBoard.updateScore(50); // Enemy destroyed
          }
        }
      }
    }
    
    // Check collisions between bullets and tanks
    for (Bullet bullet : bullets) {
      if (bullet != null) {
        // Check collision with player
        if (player != null && isColliding(bullet, player)) {
          player.setHealth(player.getHealth() - 10);
          scoreBoard.updateScore(-10); // Hit player
        }
        
        // Check collision with enemies
        for (Tank enemy : enemies) {
          if (enemy != null && isColliding(bullet, enemy)) {
            enemy.setHealth(enemy.getHealth() - 10);
            scoreBoard.updateScore(10); // Hit enemy
          }
        }
      }
    }
    
    // Check collisions between bullets and map boundaries
    for (Bullet bullet : bullets) {
      if (bullet != null) {
        if (!map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
          // Bullet went out of bounds, remove it
        }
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
    // Simple rectangle-based collision detection
    int x1 = entity1.getX();
    int y1 = entity1.getY();
    int size1 = entity1.getSize();
    
    int x2 = entity2.getX();
    int y2 = entity2.getY();
    int size2 = entity2.getSize();
    
    return (x1 < x2 + size2 &&
            x1 + size1 > x2 &&
            y1 < y2 + size2 &&
            y1 + size1 > y2);
  }
}