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
 * CollisionDetector handles collision detection between game entities.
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
    
    // Get map boundaries
    Rectangle mapBounds = map.getBoundaries();
    
    // Check collisions for player bullets with enemies
    for (Bullet bullet : bullets) {
      if (bullet == null) {
        continue;
      }
      
      // Check if bullet hits any enemy
      for (Tank enemy : enemies) {
        if (enemy != null && enemy.getHealth() > 0) {
          if (isColliding(bullet, enemy)) {
            collisions.add(new CollisionEvent("bullet_hit_enemy", bullet, enemy));
          }
        }
      }
      
      // Check if bullet hits map boundary
      if (!mapBounds.contains(bullet.getX(), bullet.getY())) {
        collisions.add(new CollisionEvent("bullet_off_screen", bullet));
      }
    }
    
    // Check collisions for player tank with enemies
    for (Tank enemy : enemies) {
      if (enemy != null && enemy.getHealth() > 0) {
        if (isColliding(player, enemy)) {
          collisions.add(new CollisionEvent("player_hit_enemy", player, enemy));
        }
      }
    }
    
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
    Rectangle rect1 = obj1.getBoundary();
    Rectangle rect2 = obj2.getBoundary();
    return rect1.intersects(rect2);
  }
  
  /**
   * Represents a collision event between game entities.
   */
  public static class CollisionEvent {
    private final String type;
    private final GameEntity entity1;
    private final GameEntity entity2;
    
    /**
     * Creates a collision event with two entities.
     *
     * @param type the type of collision
     * @param entity1 first entity involved in collision
     * @param entity2 second entity involved in collision
     */
    public CollisionEvent(String type, GameEntity entity1, GameEntity entity2) {
      this.type = type;
      this.entity1 = entity1;
      this.entity2 = entity2;
    }
    
    /**
     * Creates a collision event with one entity (e.g., bullet off screen).
     *
     * @param type the type of collision
     * @param entity1 the entity involved in collision
     */
    public CollisionEvent(String type, GameEntity entity1) {
      this(type, entity1, null);
    }
    
    /**
     * Gets the type of collision.
     *
     * @return the collision type
     */
    public String getType() {
      return type;
    }
    
    /**
     * Gets the first entity involved in collision.
     *
     * @return the first entity
     */
    public GameEntity getEntity1() {
      return entity1;
    }
    
    /**
     * Gets the second entity involved in collision.
     *
     * @return the second entity or null if not applicable
     */
    public GameEntity getEntity2() {
      return entity2;
    }
  }
}