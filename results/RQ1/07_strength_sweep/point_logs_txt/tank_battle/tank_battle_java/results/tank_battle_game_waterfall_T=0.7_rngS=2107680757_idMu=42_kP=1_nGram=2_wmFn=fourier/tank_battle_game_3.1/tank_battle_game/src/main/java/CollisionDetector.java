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
      
      // Check if bullet is within map boundaries
      if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
        // Remove bullet if out of bounds
        bullets[i] = null;
        continue;
      }
      
      // Check collision with each enemy
      for (int j = 0; j < enemies.length; j++) {
        Tank enemy = enemies[j];
        if (enemy == null) continue;
        
        // Simple bounding box collision detection
        if (isColliding(bullet, enemy)) {
          // Reduce enemy health
          enemy.setHealth(enemy.getHealth() - 10);
          
          // Remove bullet on hit
          bullets[i] = null;
          
          // Update score (assuming a hit gives 10 points)
          game.getScoreBoard().updateScore(10);
          
          // Remove destroyed enemy
          if (enemy.getHealth() <= 0) {
            enemies[j] = null;
          }
          
          // Break since bullet is destroyed
          break;
        }
      }
      
      // Check collision with player
      if (isColliding(bullet, player)) {
        // Reduce player health
        player.setHealth(player.getHealth() - 10);
        
        // Remove bullet on hit
        bullets[i] = null;
        
        // Update score (assuming a hit gives 5 points)
        game.getScoreBoard().updateScore(5);
      }
    }
    
    // Clean up null bullets
    Bullet[] cleanedBullets = new Bullet[0];
    for (Bullet bullet : bullets) {
      if (bullet != null) {
        Bullet[] temp = new Bullet[cleanedBullets.length + 1];
        System.arraycopy(cleanedBullets, 0, temp, 0, cleanedBullets.length);
        temp[cleanedBullets.length] = bullet;
        cleanedBullets = temp;
      }
    }
    game.setBullets(cleanedBullets);
  }
  
  /**
   * Checks if two game entities are colliding.
   *
   * @param bullet the bullet entity
   * @param tank the tank entity
   * @return true if they are colliding, false otherwise
   */
  private boolean isColliding(Bullet bullet, Tank tank) {
    // Simple circle collision detection (assuming tank and bullet are circles)
    // Using distance formula: sqrt((x2-x1)^2 + (y2-y1)^2)
    int dx = bullet.getX() - tank.getX();
    int dy = bullet.getY() - tank.getY();
    int distanceSquared = dx * dx + dy * dy;
    
    // Assuming both entities have a radius of 10 units
    int collisionRadius = 10;
    return distanceSquared <= collisionRadius * collisionRadius;
  }
}