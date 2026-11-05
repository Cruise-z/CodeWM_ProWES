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
   * Checks if two game objects are colliding based on their positions and sizes.
   *
   * @param obj1 first game object
   * @param obj2 second game object
   * @return true if the objects are colliding, false otherwise
   */
  private boolean isColliding(GameEntity obj1, GameEntity obj2) {
    Rectangle rect1 = new Rectangle(obj1.getX(), obj1.getY(), obj1.getSize(), obj1.getSize());
    Rectangle rect2 = new Rectangle(obj2.getX(), obj2.getY(), obj2.getSize(), obj2.getSize());
    return rect1.intersects(rect2);
  }
  
  /**
   * Checks if a tank has collided with map boundaries.
   *
   * @param tank the tank to check
   * @param map the game map
   * @param collisions list to add collision events to
   */
  private void checkTankBoundaryCollisions(Tank tank, Map map, List<Object> collisions) {
    Rectangle boundaries = map.getBoundaries();
    Rectangle tankRect = new Rectangle(tank.getX(), tank.getY(), tank.getSize(), tank.getSize());
    
    if (!boundaries.contains(tankRect)) {
      collisions.add(new BoundaryCollisionEvent(tank, boundaries));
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
        collisions.add(new BoundaryCollisionEvent(bullet, boundaries));
      }
    }
  }
  
  /**
   * Abstract base class for collision events.
   */
  private abstract static class CollisionEvent {
    protected GameEntity entity1;
    protected GameEntity entity2;
    
    public CollisionEvent(GameEntity entity1, GameEntity entity2) {
      this.entity1 = entity1;
      this.entity2 = entity2;
    }
  }
  
  /**
   * Represents a collision between a bullet and a tank.
   */
  private static class BulletTankCollisionEvent extends CollisionEvent {
    public BulletTankCollisionEvent(Bullet bullet, Tank tank) {
      super(bullet, tank);
    }
  }
  
  /**
   * Represents a collision between a game entity and map boundaries.
   */
  private static class BoundaryCollisionEvent extends CollisionEvent {
    private Rectangle boundaries;
    
    public BoundaryCollisionEvent(GameEntity entity, Rectangle boundaries) {
      super(entity, null);
      this.boundaries = boundaries;
    }
  }
  
  /**
   * Interface for game entities that can be checked for collisions.
   */
  private interface GameEntity {
    int getX();
    int getY();
    int getSize();
  }
}