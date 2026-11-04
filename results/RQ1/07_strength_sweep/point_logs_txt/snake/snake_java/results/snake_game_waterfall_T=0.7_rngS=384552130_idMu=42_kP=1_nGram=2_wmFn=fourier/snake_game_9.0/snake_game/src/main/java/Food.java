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
 * Food class implements food generation and consumption logic.
 */
public class Food {
  private static final int UNIT_SIZE = 25;
  private Point position;
  private Random random;

  /**
   * Constructor initializes the food at a random position.
   */
  public Food() {
    this.random = new Random();
    generate();
  }

  /**
   * Generates a new food position at a random location on the game board.
   */
  public void generate() {
    // Generate random coordinates within the game board boundaries
    int x = random.nextInt(24) * UNIT_SIZE; // 24 possible positions (0-23)
    int y = random.nextInt(24) * UNIT_SIZE; // 24 possible positions (0-23)
    
    this.position = new Point(x, y);
  }

  /**
   * Gets the current position of the food.
   *
   * @return Point representing the food position
   */
  public Point getPosition() {
    return position;
  }

  /**
   * Consumes the food (currently just a placeholder method).
   * In a more complex implementation, this might trigger additional logic.
   */
  public void consume() {
    // Currently does nothing, but could be extended to handle food consumption
    // For example, triggering generation of new food or adjusting score
  }
}