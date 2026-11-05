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
   * Detects collisions between tanks, bullets, and the map boundaries.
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
      if (isColliding(bullet, player)) {
        collisions.add(new CollisionEvent(bullet, player));
        continue;
      }
      
      // Check collision with enemy tanks
      for (Tank enemy : enemies) {
        if (enemy != null && isColliding(bullet, enemy)) {
          collisions.add(new CollisionEvent(bullet, enemy));
          break; // A bullet can only hit one target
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
   * Checks if two game objects are colliding.
   *
   * @param obj1 first game object
   * @param obj2 second game object
   * @return true if they are colliding, false otherwise
   */
  private boolean isColliding(GameEntity obj1, GameEntity obj2) {
    Rectangle rect1 = obj1.getBoundingRectangle();
    Rectangle rect2 = obj2.getBoundingRectangle();
    return rect1.intersects(rect2);
  }
  
  /**
   * Checks for collisions between a tank and map boundaries.
   *
   * @param tank the tank to check
   * @param map the game map
   * @param collisions list to add collision events to
   */
  private void checkTankBoundaryCollisions(Tank tank, Map map, List<Object> collisions) {
    Rectangle tankBounds = tank.getBoundingRectangle();
    Rectangle mapBounds = map.getBoundaries();
    
    if (!mapBounds.contains(tankBounds)) {
      collisions.add(new CollisionEvent(tank, map));
    }
  }
  
  /**
   * Checks for collisions between bullets and map boundaries.
   *
   * @param bullets array of bullets to check
   * @param map the game map
   * @param collisions list to add collision events to
   */
  private void checkBulletBoundaryCollisions(Bullet[] bullets, Map map, List<Object> collisions) {
    Rectangle mapBounds = map.getBoundaries();
    
    for (Bullet bullet : bullets) {
      if (bullet == null) {
        continue;
      }
      
      Rectangle bulletBounds = bullet.getBoundingRectangle();
      if (!mapBounds.contains(bulletBounds)) {
        collisions.add(new CollisionEvent(bullet, map));
      }
    }
  }
  
  /**
   * Represents a collision event between two game entities.
   */
  public static class CollisionEvent {
    private final GameEntity entity1;
    private final GameEntity entity2;
    
    /**
     * Constructor for a collision event.
     *
     * @param entity1 first entity involved in collision
     * @param entity2 second entity involved in collision
     */
    public CollisionEvent(GameEntity entity1, GameEntity entity2) {
      this.entity1 = entity1;
      this.entity2 = entity2;
    }
    
    /**
     * Gets the first entity involved in the collision.
     *
     * @return the first entity
     */
    public GameEntity getEntity1() {
      return entity1;
    }
    
    /**
     * Gets the second entity involved in the collision.
     *
     * @return the second entity
     */
    public GameEntity getEntity2() {
      return entity2;
    }
  }
}