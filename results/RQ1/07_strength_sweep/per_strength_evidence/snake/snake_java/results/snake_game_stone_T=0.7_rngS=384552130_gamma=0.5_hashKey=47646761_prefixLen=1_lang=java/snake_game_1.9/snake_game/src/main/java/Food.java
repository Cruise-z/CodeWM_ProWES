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
 * Food represents the food entity in the game, handling generation and consumption.
 */
public class Food {
  private static final int UNIT_SIZE = 25;
  private Point position;
  private final Random random;

  /**
   * Constructor initializes the food with a random position.
   */
  public Food() {
    this.random = new Random();
    this.position = new Point();
    generate(null, null);
  }

  /**
   * Generates a new position for the food, avoiding snake and map boundaries.
   *
   * @param snake The snake instance to avoid when generating food position
   * @param map The map instance to check boundaries
   */
  public void generate(Snake snake, Map map) {
    int boardWidth = 600;
    int boardHeight = 600;
    
    boolean validPosition = false;
    while (!validPosition) {
      // Generate random position within board bounds
      int x = random.nextInt(boardWidth / UNIT_SIZE) * UNIT_SIZE;
      int y = random.nextInt(boardHeight / UNIT_SIZE) * UNIT_SIZE;
      
      // Check if position is valid (not on snake body)
      validPosition = true;
      if (snake != null) {
        for (Point segment : snake.getBody()) {
          if (segment.x == x && segment.y == y) {
            validPosition = false;
            break;
          }
        }
      }
      
      // If map is provided, also check boundaries
      if (map != null && validPosition) {
        validPosition = !map.checkCollision(new Point(x, y), boardWidth, boardHeight);
      }
      
      // If no snake or map provided, just generate a basic valid position
      if (snake == null && map == null) {
        validPosition = true;
      }
      
      // Store the generated position
      if (validPosition) {
        position.setLocation(x, y);
      }
    }
  }

  /**
   * Consumes the food, which currently just means generating a new position.
   */
  public void consume() {
    generate(null, null);
  }

  /**
   * Gets the current position of the food.
   *
   * @return Point representing the food position
   */
  public Point getPosition() {
    return new Point(position);
  }
}