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
    
    // Check collisions between player and enemies
    for (Tank enemy : enemies) {
      if (enemy != null && player != null) {
        if (isColliding(player, enemy)) {
          collisions.add(new CollisionEvent(player, enemy));
        }
      }
    }
    
    // Check collisions between bullets and enemies
    for (Bullet bullet : bullets) {
      if (bullet != null) {
        for (Tank enemy : enemies) {
          if (enemy != null) {
            if (isColliding(bullet, enemy)) {
              collisions.add(new CollisionEvent(bullet, enemy));
            }
          }
        }
      }
    }
    
    // Check collisions between bullets and map boundaries
    for (Bullet bullet : bullets) {
      if (bullet != null) {
        if (!map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
          collisions.add(new CollisionEvent(bullet, map));
        }
      }
    }
    
    return collisions;
  }
  
  /**
   * Checks if two game entities are colliding.
   *
   * @param entity1 first entity
   * @param entity2 second entity
   * @return true if entities are colliding, false otherwise
   */
  private boolean isColliding(GameEntity entity1, GameEntity entity2) {
    Rectangle rect1 = getBounds(entity1);
    Rectangle rect2 = getBounds(entity2);
    return rect1.intersects(rect2);
  }
  
  /**
   * Gets the bounding rectangle of a game entity.
   *
   * @param entity the game entity
   * @return a Rectangle representing the entity's bounds
   */
  private Rectangle getBounds(GameEntity entity) {
    if (entity instanceof Tank) {
      Tank tank = (Tank) entity;
      return new Rectangle(tank.getX(), tank.getY(), 30, 30);
    } else if (entity instanceof Bullet) {
      Bullet bullet = (Bullet) entity;
      return new Rectangle(bullet.getX(), bullet.getY(), 5, 5);
    } else if (entity instanceof Map) {
      Map map = (Map) entity;
      return map.getBoundaries();
    }
    return new Rectangle(0, 0, 0, 0);
  }
  
  /**
   * Represents a collision event between two game entities.
   */
  public static class CollisionEvent {
    private final Object entity1;
    private final Object entity2;
    
    /**
     * Constructor for a collision event.
     *
     * @param entity1 first entity involved in collision
     * @param entity2 second entity involved in collision
     */
    public CollisionEvent(Object entity1, Object entity2) {
      this.entity1 = entity1;
      this.entity2 = entity2;
    }
    
    /**
     * Gets the first entity involved in the collision.
     *
     * @return the first entity
     */
    public Object getEntity1() {
      return entity1;
    }
    
    /**
     * Gets the second entity involved in the collision.
     *
     * @return the second entity
     */
    public Object getEntity2() {
      return entity2;
    }
  }
}