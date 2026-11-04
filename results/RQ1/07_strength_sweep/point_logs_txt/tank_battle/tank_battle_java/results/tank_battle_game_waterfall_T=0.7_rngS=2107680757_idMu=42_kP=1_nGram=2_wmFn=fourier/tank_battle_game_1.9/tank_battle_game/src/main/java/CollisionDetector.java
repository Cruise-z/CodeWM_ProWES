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
   * Detects collisions between bullets, tanks, and map boundaries.
   *
   * @param bullets Array of bullets in the game
   * @param enemies Array of enemy tanks
   * @param player  The player tank
   * @param map     The game map
   */
  public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
    // Check collisions between bullets and tanks
    for (int i = 0; i < bullets.length; i++) {
      Bullet bullet = bullets[i];
      
      // Check collision with player tank
      if (isColliding(bullet, player)) {
        player.setHealth(player.getHealth() - 10);
        // Remove the bullet after collision
        bullets = removeBullet(bullets, i);
        i--; // Adjust index after removal
        continue;
      }
      
      // Check collision with enemy tanks
      for (int j = 0; j < enemies.length; j++) {
        Tank enemy = enemies[j];
        if (isColliding(bullet, enemy)) {
          enemy.setHealth(enemy.getHealth() - 10);
          // Remove the bullet after collision
          bullets = removeBullet(bullets, i);
          i--; // Adjust index after removal
          break;
        }
      }
    }
    
    // Check collisions between tanks and map boundaries
    checkTankBoundaryCollisions(enemies, map);
    checkTankBoundaryCollisions(new Tank[]{player}, map);
  }
  
  /**
   * Checks if two game entities are colliding.
   *
   * @param entity1 First game entity
   * @param entity2 Second game entity
   * @return true if entities are colliding, false otherwise
   */
  private boolean isColliding(GameEntity entity1, GameEntity entity2) {
    return entity1.getX() < entity2.getX() + entity2.getWidth() &&
           entity1.getX() + entity1.getWidth() > entity2.getX() &&
           entity1.getY() < entity2.getY() + entity2.getHeight() &&
           entity1.getY() + entity1.getHeight() > entity2.getY();
  }
  
  /**
   * Checks if tanks collide with map boundaries.
   *
   * @param tanks Array of tanks to check
   * @param map   The game map
   */
  private void checkTankBoundaryCollisions(Tank[] tanks, Map map) {
    Rectangle boundaries = map.getBoundaries();
    for (Tank tank : tanks) {
      // Check if tank is outside the map boundaries
      if (tank.getX() < boundaries.x || 
          tank.getX() + tank.getWidth() > boundaries.x + boundaries.width ||
          tank.getY() < boundaries.y || 
          tank.getY() + tank.getHeight() > boundaries.y + boundaries.height) {
        // Simple bounce back logic
        if (tank.getX() < boundaries.x) {
          tank.setX(boundaries.x);
        }
        if (tank.getX() + tank.getWidth() > boundaries.x + boundaries.width) {
          tank.setX(boundaries.x + boundaries.width - tank.getWidth());
        }
        if (tank.getY() < boundaries.y) {
          tank.setY(boundaries.y);
        }
        if (tank.getY() + tank.getHeight() > boundaries.y + boundaries.height) {
          tank.setY(boundaries.y + boundaries.height - tank.getHeight());
        }
      }
    }
  }
  
  /**
   * Removes a bullet from the array of bullets.
   *
   * @param existingBullets The current array of bullets
   * @param indexToRemove   The index of the bullet to remove
   * @return A new array with the bullet removed
   */
  private Bullet[] removeBullet(Bullet[] existingBullets, int indexToRemove) {
    if (indexToRemove < 0 || indexToRemove >= existingBullets.length) {
      return existingBullets;
    }
    
    Bullet[] newBullets = new Bullet[existingBullets.length - 1];
    System.arraycopy(existingBullets, 0, newBullets, 0, indexToRemove);
    System.arraycopy(existingBullets, indexToRemove + 1, newBullets, indexToRemove, 
                     existingBullets.length - indexToRemove - 1);
    return newBullets;
  }
}