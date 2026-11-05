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

import java.awt.Rectangle;

/**
 * CollisionDetector class handles collision detection between game entities.
 */
public class CollisionDetector {
  
  /**
   * Detects collisions between bullets and tanks.
   *
   * @param bullets Array of bullets to check for collisions
   * @param enemies Array of enemy tanks to check for collisions
   * @param player Player tank to check for collisions
   */
  public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
    // Check collisions between bullets and enemy tanks
    for (Bullet bullet : bullets) {
      for (Tank enemy : enemies) {
        if (isColliding(bullet, enemy)) {
          // Reduce health of enemy tank
          enemy.setHealth(enemy.getHealth() - 25);
        }
      }
      
      // Check collision with player tank
      if (isColliding(bullet, player)) {
        // Reduce health of player tank
        player.setHealth(player.getHealth() - 25);
      }
    }
  }
  
  /**
   * Checks if a tank collides with map boundaries.
   *
   * @param tank The tank to check
   * @param boundaries Rectangle representing map boundaries
   */
  public void checkBoundaryCollision(Tank tank, Rectangle boundaries) {
    // Get tank boundaries
    Rectangle tankBounds = new Rectangle(
        tank.getX(), 
        tank.getY(), 
        30, // Assuming tank size is 30x30
        30
    );
    
    // Check if tank is outside boundaries
    if (!boundaries.contains(tankBounds)) {
      // Reset tank to within boundaries
      tank.setX(Math.max(boundaries.x, Math.min(boundaries.x + boundaries.width - 30, tank.getX())));
      tank.setY(Math.max(boundaries.y, Math.min(boundaries.y + boundaries.height - 30, tank.getY())));
    }
  }
  
  /**
   * Checks if two game objects are colliding.
   *
   * @param obj1 First game object
   * @param obj2 Second game object
   * @return true if objects are colliding, false otherwise
   */
  private boolean isColliding(GameEntity obj1, GameEntity obj2) {
    Rectangle bounds1 = obj1.getBounds();
    Rectangle bounds2 = obj2.getBounds();
    return bounds1.intersects(bounds2);
  }
}