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
   * @param player the player tank
   * @param enemies array of enemy tanks
   * @param bullets array of bullets
   */
  public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets) {
    // Check player-bullet collisions
    for (Bullet bullet : bullets) {
      if (isColliding(player, bullet)) {
        player.setHealth(player.getHealth() - 10);
      }
    }
    
    // Check enemy-bullet collisions
    for (Tank enemy : enemies) {
      for (Bullet bullet : bullets) {
        if (isColliding(enemy, bullet)) {
          enemy.setHealth(enemy.getHealth() - 10);
        }
      }
    }
    
    // Check player-enemy collisions
    for (Tank enemy : enemies) {
      if (isColliding(player, enemy)) {
        player.setHealth(player.getHealth() - 20);
        enemy.setHealth(enemy.getHealth() - 20);
      }
    }
  }
  
  /**
   * Checks if two game entities are colliding.
   *
   * @param entity1 first game entity
   * @param entity2 second game entity
   * @return true if the entities are colliding, false otherwise
   */
  private boolean isColliding(GameEntity entity1, GameEntity entity2) {
    int x1 = entity1.getX();
    int y1 = entity1.getY();
    int size1 = entity1.getSize();
    
    int x2 = entity2.getX();
    int y2 = entity2.getY();
    int size2 = entity2.getSize();
    
    // Simple axis-aligned bounding box collision detection
    return (x1 < x2 + size2 &&
            x1 + size1 > x2 &&
            y1 < y2 + size2 &&
            y1 + size1 > y2);
  }
}