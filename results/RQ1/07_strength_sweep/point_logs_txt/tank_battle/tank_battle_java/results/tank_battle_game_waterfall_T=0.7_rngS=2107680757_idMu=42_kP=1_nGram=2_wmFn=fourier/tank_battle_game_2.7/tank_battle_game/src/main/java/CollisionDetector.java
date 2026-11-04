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
   * Detects collisions between bullets and tanks, updating scores accordingly.
   *
   * @param game the game instance containing all entities
   */
  public void detectCollisions(Game game) {
    Tank player = game.getPlayer();
    Tank[] enemies = game.getEnemies();
    Bullet[] bullets = game.getBullets();
    Map map = game.getMap();
    
    // Check collisions between bullets and enemies
    for (int i = 0; i < bullets.length; i++) {
      Bullet bullet = bullets[i];
      if (bullet == null) continue;
      
      // Check collision with each enemy
      for (int j = 0; j < enemies.length; j++) {
        Tank enemy = enemies[j];
        if (enemy == null || enemy.getHealth() <= 0) continue;
        
        if (isColliding(bullet, enemy)) {
          // Reduce enemy health
          enemy.setHealth(enemy.getHealth() - 25);
          
          // Remove the bullet
          bullets[i] = null;
          
          // Update score
          game.getScoreBoard().updateScore();
          
          // Break since bullet hit one target
          break;
        }
      }
      
      // Check collision with player
      if (player != null && player.getHealth() > 0) {
        if (isColliding(bullet, player)) {
          // Reduce player health
          player.setHealth(player.getHealth() - 25);
          
          // Remove the bullet
          bullets[i] = null;
          
          // Update score
          game.getScoreBoard().updateScore();
        }
      }
    }
    
    // Check if bullets are out of bounds
    for (int i = 0; i < bullets.length; i++) {
      Bullet bullet = bullets[i];
      if (bullet == null) continue;
      
      if (!map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
        bullets[i] = null;
      }
    }
  }
  
  /**
   * Checks if two game entities are colliding.
   *
   * @param bullet the bullet entity
   * @param tank the tank entity
   * @return true if they are colliding, false otherwise
   */
  private boolean isColliding(Bullet bullet, Tank tank) {
    // Simple bounding box collision detection
    int bulletRadius = 5;
    int tankWidth = 30;
    int tankHeight = 30;
    
    // Calculate distance between centers
    int bulletCenterX = bullet.getX();
    int bulletCenterY = bullet.getY();
    int tankCenterX = tank.getX() + tankWidth / 2;
    int tankCenterY = tank.getY() + tankHeight / 2;
    
    // Calculate distance squared (avoid sqrt for performance)
    int dx = bulletCenterX - tankCenterX;
    int dy = bulletCenterY - tankCenterY;
    int distanceSquared = dx * dx + dy * dy;
    
    // Calculate minimum distance squared for collision (sum of radii)
    int minDistanceSquared = bulletRadius * bulletRadius + Math.max(tankWidth, tankHeight) / 2 * Math.max(tankWidth, tankHeight) / 2;
    
    return distanceSquared <= minDistanceSquared;
  }
}