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
 * Food class implements food generation and consumption mechanics.
 */
public class Food {
  private static final int UNIT_SIZE = 25;
  private Point position;
  private Random random;

  /**
   * Constructor initializes the food with a random position.
   */
  public Food() {
    this.random = new Random();
    generate();
  }

  /**
   * Generates a new random position for the food.
   */
  public void generate() {
    // Generate random coordinates within the game board boundaries
    int x = random.nextInt(24) * UNIT_SIZE; // 0 to 575
    int y = random.nextInt(24) * UNIT_SIZE; // 0 to 575
    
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
   * Handles the consumption of food by the snake.
   * This method is currently a placeholder since the actual consumption
   * is handled in the Game class when snake eats food.
   */
  public void consume() {
    // This method is intentionally left empty as the actual
    // consumption logic is handled in Game.update()
  }
}