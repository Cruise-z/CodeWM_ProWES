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
 * It handles generation and consumption of food items.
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
    this.position = new Point(0, 0);
    // Generate initial food position
    generate(null);
  }

  /**
   * Generates a new food position that doesn't overlap with the snake.
   *
   * @param snake The snake object to avoid when generating food position
   */
  public void generate(Snake snake) {
    boolean validPosition = false;
    
    while (!validPosition) {
      // Generate random position within the game board
      int x = random.nextInt(24) * UNIT_SIZE;
      int y = random.nextInt(24) * UNIT_SIZE;
      
      // Check if generated position overlaps with snake
      if (snake != null) {
        boolean overlapsWithSnake = false;
        for (Point segment : snake.getBody()) {
          if (segment.x == x && segment.y == y) {
            overlapsWithSnake = true;
            break;
          }
        }
        
        if (!overlapsWithSnake) {
          position.setLocation(x, y);
          validPosition = true;
        }
      } else {
        // If no snake provided, just set the position
        position.setLocation(x, y);
        validPosition = true;
      }
    }
  }

  /**
   * Checks if the snake has eaten the food.
   *
   * @param snake The snake object to check against
   * @return true if the snake head is at the same position as the food, false otherwise
   */
  public boolean isEaten(Snake snake) {
    if (snake == null) {
      return false;
    }
    
    Point head = snake.getBody().get(0);
    return head.x == position.x && head.y == position.y;
  }

  /**
   * Draws the food on the game board.
   *
   * @param g The graphics object to draw with
   */
  public void draw(Graphics g) {
    g.setColor(Color.RED);
    g.fillOval(position.x, position.y, UNIT_SIZE, UNIT_SIZE);
  }
}