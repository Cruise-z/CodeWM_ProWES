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
   * Detects collisions between bullets and tanks.
   *
   * @param bullets array of bullets to check
   * @param enemies array of enemy tanks to check
   * @param player the player tank to check
   */
  public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
    // Check collisions between bullets and enemy tanks
    for (Bullet bullet : bullets) {
      if (bullet == null) {
        continue;
      }
      
      // Check collision with player tank
      if (isColliding(bullet, player)) {
        player.setHealth(player.getHealth() - 10);
      }
      
      // Check collision with enemy tanks
      for (Tank enemy : enemies) {
        if (enemy != null && isColliding(bullet, enemy)) {
          enemy.setHealth(enemy.getHealth() - 10);
        }
      }
    }
  }
  
  /**
   * Checks if a bullet and a tank are colliding.
   *
   * @param bullet the bullet to check
   * @param tank the tank to check
   * @return true if they are colliding, false otherwise
   */
  private boolean isColliding(Bullet bullet, Tank tank) {
    // Simple collision detection using distance comparison
    // Assuming both bullet and tank are represented as points
    int dx = bullet.getX() - tank.getX();
    int dy = bullet.getY() - tank.getY();
    int distanceSquared = dx * dx + dy * dy;
    
    // Collision threshold (distance squared)
    int collisionThresholdSquared = 25; // Adjust as needed
    
    return distanceSquared <= collisionThresholdSquared;
  }
}