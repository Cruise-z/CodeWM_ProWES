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
   * @param game the current game instance containing all entities
   */
  public void detectCollisions(Game game) {
    Tank player = game.getPlayer();
    Tank[] enemies = game.getEnemies();
    Bullet[] bullets = game.getBullets();
    Map map = game.getMap();
    
    // Check collisions between bullets and tanks
    for (int i = 0; i < bullets.length; i++) {
      Bullet bullet = bullets[i];
      if (bullet == null) {
        continue;
      }
      
      // Check if bullet is out of bounds
      if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
        // Remove bullet from array
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        int index = 0;
        for (int j = 0; j < bullets.length; j++) {
          if (j != i) {
            newBullets[index++] = bullets[j];
          }
        }
        game.setBullets(newBullets);
        continue;
      }
      
      // Check collision with player tank
      if (isColliding(player, bullet)) {
        player.setHealth(player.getHealth() - 10);
        // Remove bullet from array
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        int index = 0;
        for (int j = 0; j < bullets.length; j++) {
          if (j != i) {
            newBullets[index++] = bullets[j];
          }
        }
        game.setBullets(newBullets);
        continue;
      }
      
      // Check collision with enemy tanks
      for (int j = 0; j < enemies.length; j++) {
        Tank enemy = enemies[j];
        if (enemy == null) {
          continue;
        }
        
        if (isColliding(enemy, bullet)) {
          enemy.setHealth(enemy.getHealth() - 10);
          // Remove bullet from array
          Bullet[] newBullets = new Bullet[bullets.length - 1];
          int index = 0;
          for (int k = 0; k < bullets.length; k++) {
            if (k != i) {
              newBullets[index++] = bullets[k];
            }
          }
          game.setBullets(newBullets);
          
          // Update score when enemy is hit
          game.getScoreBoard().updateScore();
          break;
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
  private boolean isColliding(Tank entity1, Bullet entity2) {
    // Simple bounding box collision detection
    int entity1Width = 20; // Assuming tank width is 20
    int entity1Height = 20; // Assuming tank height is 20
    int entity2Width = 5; // Assuming bullet width is 5
    int entity2Height = 5; // Assuming bullet height is 5
    
    return (entity1.getX() < entity2.getX() + entity2Width &&
            entity1.getX() + entity1Width > entity2.getX() &&
            entity1.getY() < entity2.getY() + entity2Height &&
            entity1.getY() + entity1Height > entity2.getY());
  }
}