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
 * CollisionDetector class provides methods to detect collisions between game entities.
 */
public class CollisionDetector {
  
  /**
   * Checks if two game entities (tank and bullet) are colliding.
   *
   * @param bullet The bullet to check collision with
   * @param tank The tank to check collision with
   * @return true if the bullet and tank are colliding, false otherwise
   */
  public boolean isColliding(Bullet bullet, Tank tank) {
    // Simple bounding box collision detection
    // Assuming both tank and bullet have a rectangular shape with width and height of 20
    final int ENTITY_WIDTH = 20;
    final int ENTITY_HEIGHT = 20;
    
    return (bullet.getX() < tank.getX() + ENTITY_WIDTH &&
            bullet.getX() + ENTITY_WIDTH > tank.getX() &&
            bullet.getY() < tank.getY() + ENTITY_HEIGHT &&
            bullet.getY() + ENTITY_HEIGHT > tank.getY());
  }
}