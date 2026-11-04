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
 * Food class implements food generation and consumption behavior.
 */
public class Food {
  private static final int UNIT_SIZE = 25;
  private static final int BOARD_WIDTH = 600;
  private static final int BOARD_HEIGHT = 600;
  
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
   * Generates a new food position at a random location on the board.
   */
  public void generate() {
    int x = random.nextInt(BOARD_WIDTH / UNIT_SIZE) * UNIT_SIZE;
    int y = random.nextInt(BOARD_HEIGHT / UNIT_SIZE) * UNIT_SIZE;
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
   * Handles food consumption (currently just a placeholder).
   * In a real implementation, this might trigger re-generation or other effects.
   */
  public void consume() {
    // Currently empty, but could be extended to handle consumption effects
  }
}