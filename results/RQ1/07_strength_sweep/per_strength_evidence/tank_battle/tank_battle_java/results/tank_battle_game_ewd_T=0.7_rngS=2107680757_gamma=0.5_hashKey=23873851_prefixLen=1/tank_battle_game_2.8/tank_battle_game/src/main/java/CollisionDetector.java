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
   * Detects collisions between tanks, bullets, and map boundaries.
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
          if (player.getHealth() <= 0) {
            scoreBoard.updateScore(-100); // Player loses points
          }
        }
      }
    }
    
    // Check collisions between bullets and tanks
    for (int i = 0; i < bullets.length; i++) {
      Bullet bullet = bullets[i];
      if (bullet == null) {
        continue;
      }
      
      // Check collision with player
      if (player != null && isColliding(bullet, player)) {
        player.setHealth(player.getHealth() - 10);
        // Remove the bullet
        bullets[i] = null;
        scoreBoard.updateScore(10); // Player gains points
        continue;
      }
      
      // Check collision with enemies
      for (int j = 0; j < enemies.length; j++) {
        Tank enemy = enemies[j];
        if (enemy != null && isColliding(bullet, enemy)) {
          enemy.setHealth(enemy.getHealth() - 10);
          // Remove the bullet
          bullets[i] = null;
          scoreBoard.updateScore(50); // Player gains points
          break;
        }
      }
    }
    
    // Check collisions between bullets and map boundaries
    for (int i = 0; i < bullets.length; i++) {
      Bullet bullet = bullets[i];
      if (bullet != null && !map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
        // Remove the bullet if it goes out of bounds
        bullets[i] = null;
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