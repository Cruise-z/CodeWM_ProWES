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

import java.awt.*;
import java.util.Random;

/**
 * Food represents the food entity in the game that the snake can consume.
 */
public class Food {
  private Point position;
  private static final int UNIT_SIZE = 25;
  private static final Random random = new Random();

  /**
   * Constructor initializes the food at a random position.
   */
  public Food() {
    this.position = new Point();
    generate(null, null);
  }

  /**
   * Generate food at a random position that does not collide with the snake or map boundaries.
   *
   * @param snake The snake instance to avoid collision with
   * @param map The map instance to check boundaries
   */
  public void generate(Snake snake, Map map) {
    if (snake == null || map == null) {
      // Simple random generation when no collision checking needed
      int x = random.nextInt(24) * UNIT_SIZE;
      int y = random.nextInt(24) * UNIT_SIZE;
      position.setLocation(x, y);
      return;
    }

    boolean validPosition = false;
    while (!validPosition) {
      int x = random.nextInt(24) * UNIT_SIZE;
      int y = random.nextInt(24) * UNIT_SIZE;
      Point newPosition = new Point(x, y);
      
      // Check if position collides with snake body
      boolean collisionWithSnake = false;
      for (Point segment : snake.getBody()) {
        if (segment.equals(newPosition)) {
          collisionWithSnake = true;
          break;
        }
      }
      
      // Check if position is within map bounds (assuming map size is 600x600)
      boolean withinBounds = (x >= 0 && x < 600 && y >= 0 && y < 600);
      
      if (!collisionWithSnake && withinBounds) {
        position.setLocation(x, y);
        validPosition = true;
      }
    }
  }

  /**
   * Get the current position of the food.
   *
   * @return The position as a Point
   */
  public Point getPosition() {
    return position;
  }

  /**
   * Consume the food (placeholder method for potential future use).
   */
  public void consume() {
    // In current implementation, food is regenerated after being consumed
    // This method could be extended for more complex behavior
  }
}