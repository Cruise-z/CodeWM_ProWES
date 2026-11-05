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
import java.util.ArrayList;
import java.util.List;

/**
 * CollisionDetector provides methods to detect collisions between game entities.
 */
public class CollisionDetector {
  
  /**
   * Detects collisions between tanks, bullets, and map boundaries.
   *
   * @param player the player tank
   * @param enemies array of enemy tanks
   * @param bullets array of bullets
   * @param map the game map
   * @return a list of collision events
   */
  public List<Object> detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
    List<Object> collisions = new ArrayList<>();
    
    // Check collisions between bullets and tanks
    for (Bullet bullet : bullets) {
      if (bullet == null) {
        continue;
      }
      
      // Check collision with player tank
      if (checkCollision(bullet, player)) {
        collisions.add(new CollisionEvent(bullet, player));
        continue;
      }
      
      // Check collision with enemy tanks
      for (Tank enemy : enemies) {
        if (enemy != null && checkCollision(bullet, enemy)) {
          collisions.add(new CollisionEvent(bullet, enemy));
          break; // A bullet hits only one target
        }
      }
    }
    
    // Check collisions between tanks and map boundaries
    checkTankBoundaryCollisions(player, map, collisions);
    for (Tank enemy : enemies) {
      if (enemy != null) {
        checkTankBoundaryCollisions(enemy, map, collisions);
      }
    }
    
    // Check collisions between bullets and map boundaries
    checkBulletBoundaryCollisions(bullets, map, collisions);
    
    return collisions;
  }
  
  /**
   * Checks if a bullet and a tank are colliding.
   *
   * @param bullet the bullet to check
   * @param tank the tank to check
   * @return true if they are colliding, false otherwise
   */
  private boolean checkCollision(Bullet bullet, Tank tank) {
    Rectangle bulletRect = new Rectangle(bullet.getX(), bullet.getY(), bullet.getSize(), bullet.getSize());
    Rectangle tankRect = new Rectangle(tank.getX(), tank.getY(), 30, 30); // Tank size is 30x30
    
    return bulletRect.intersects(tankRect);
  }
  
  /**
   * Checks if a tank has collided with map boundaries.
   *
   * @param tank the tank to check
   * @param map the game map
   * @param collisions list to add collision events to
   */
  private void checkTankBoundaryCollisions(Tank tank, Map map, List<Object> collisions) {
    Rectangle tankRect = new Rectangle(tank.getX(), tank.getY(), 30, 30);
    Rectangle boundaries = map.getBoundaries();
    
    if (!boundaries.contains(tankRect)) {
      collisions.add(new CollisionEvent(tank, boundaries));
    }
  }
  
  /**
   * Checks if bullets have collided with map boundaries.
   *
   * @param bullets array of bullets to check
   * @param map the game map
   * @param collisions list to add collision events to
   */
  private void checkBulletBoundaryCollisions(Bullet[] bullets, Map map, List<Object> collisions) {
    Rectangle boundaries = map.getBoundaries();
    
    for (Bullet bullet : bullets) {
      if (bullet == null) {
        continue;
      }
      
      Rectangle bulletRect = new Rectangle(bullet.getX(), bullet.getY(), bullet.getSize(), bullet.getSize());
      
      if (!boundaries.contains(bulletRect)) {
        collisions.add(new CollisionEvent(bullet, boundaries));
      }
    }
  }
  
  /**
   * Represents a collision event between two game objects.
   */
  public static class CollisionEvent {
    private Object object1;
    private Object object2;
    
    /**
     * Constructor for a collision event.
     *
     * @param object1 the first object involved in the collision
     * @param object2 the second object involved in the collision
     */
    public CollisionEvent(Object object1, Object object2) {
      this.object1 = object1;
      this.object2 = object2;
    }
    
    /**
     * Gets the first object in the collision.
     *
     * @return the first object
     */
    public Object getObject1() {
      return object1;
    }
    
    /**
     * Gets the second object in the collision.
     *
     * @return the second object
     */
    public Object getObject2() {
      return object2;
    }
  }
}