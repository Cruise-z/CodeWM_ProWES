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
 * Food represents the food entity in the game.
 * It handles generation and consumption of food.
 */
public class Food {
  private static final int UNIT_SIZE = 25;
  private Point position;
  private final Random random;

  /**
   * Constructor for Food class.
   * Initializes the food with a random position.
   */
  public Food() {
    this.random = new Random();
    this.position = new Point();
    generate(null, null); // Generate initial position
  }

  /**
   * Generates a new position for the food, avoiding snake and map boundaries.
   *
   * @param snake The snake object to avoid when generating food position
   * @param map The map object to ensure food is within bounds
   */
  public void generate(Snake snake, Map map) {
    boolean validPosition = false;
    
    while (!validPosition) {
      // Generate random x and y coordinates within the board
      int x = random.nextInt(24) * UNIT_SIZE;  // 0 to 575
      int y = random.nextInt(24) * UNIT_SIZE;  // 0 to 575
      
      position.setLocation(x, y);
      
      // Check if position is valid (not on snake body and within map bounds)
      validPosition = true;
      
      // If snake exists, check that food doesn't appear on snake
      if (snake != null) {
        for (Point segment : snake.getBody()) {
          if (segment.equals(position)) {
            validPosition = false;
            break;
          }
        }
      }
      
      // If map exists, ensure food is within map bounds
      if (map != null && validPosition) {
        validPosition = map.isInBounds(position);
      }
    }
  }

  /**
   * Checks if the snake has consumed the food.
   *
   * @param snake The snake to check against
   * @return true if snake head is at food position, false otherwise
   */
  public boolean consume(Snake snake) {
    if (snake == null) {
      return false;
    }
    
    Point head = snake.getHead();
    return head.equals(position);
  }

  /**
   * Gets the current position of the food.
   *
   * @return Point representing food position
   */
  public Point getPosition() {
    return new Point(position);
  }

  /**
   * Draws the food on the screen.
   *
   * @param g The Graphics object used for drawing
   */
  public void draw(Graphics g) {
    g.setColor(Color.RED);
    g.fillOval(position.x, position.y, UNIT_SIZE, UNIT_SIZE);
    
    // Add a highlight to make it more visible
    g.setColor(Color.WHITE);
    g.fillOval(position.x + 5, position.y + 5, 5, 5);
  }
}