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
    // Check player-bullet collisions
    for (Bullet bullet : bullets) {
      if (bullet != null && player != null) {
        if (isColliding(player, bullet)) {
          player.setHealth(player.getHealth() - 10);
        }
      }
    }
    
    // Check enemy-bullet collisions
    for (Tank enemy : enemies) {
      for (Bullet bullet : bullets) {
        if (bullet != null && enemy != null) {
          if (isColliding(enemy, bullet)) {
            enemy.setHealth(enemy.getHealth() - 10);
          }
        }
      }
    }
    
    // Check bullet-map boundary collisions
    // This is handled in the Game class moveBullets method
  }
  
  /**
   * Checks if two game entities are colliding.
   *
   * @param entity1 first game entity (tank or bullet)
   * @param entity2 second game entity (tank or bullet)
   * @return true if entities are colliding, false otherwise
   */
  private boolean isColliding(GameEntity entity1, GameEntity entity2) {
    // Simple bounding box collision detection
    return (Math.abs(entity1.getX() - entity2.getX()) < 20) && 
           (Math.abs(entity1.getY() - entity2.getY()) < 20);
  }
}