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
  private final Random random;

  /**
   * Constructor initializes the food with a random position.
   */
  public Food() {
    this.position = new Point();
    this.random = new Random();
    // Initialize with a random position
    resetPosition();
  }

  /**
   * Generate a new position for the food, ensuring it doesn't overlap with the snake or walls.
   *
   * @param snake The snake instance to avoid overlapping with
   * @param map The game map to ensure food is within bounds
   */
  public void generate(Snake snake, Map map) {
    boolean validPosition = false;
    
    while (!validPosition) {
      // Generate random coordinates within the game board
      int x = random.nextInt(map.getWidth() / 25) * 25;
      int y = random.nextInt(map.getHeight() / 25) * 25;
      
      // Create a temporary point for checking
      Point newPosition = new Point(x, y);
      
      // Check if position is valid (not on snake body and within map bounds)
      if (!snake.getBody().contains(newPosition) && map.isWithinBounds(newPosition)) {
        position = newPosition;
        validPosition = true;
      }
    }
  }

  /**
   * Reset the food position to a random location.
   */
  public void resetPosition() {
    position.setLocation(random.nextInt(24) * 25, random.nextInt(24) * 25);
  }

  /**
   * Get the current position of the food.
   *
   * @return The position of the food as a Point
   */
  public Point getPosition() {
    return position;
  }

  /**
   * Consume the food (currently just resets the position).
   * In a more complex implementation, this could trigger scoring or other events.
   */
  public void consume() {
    resetPosition();
  }
}