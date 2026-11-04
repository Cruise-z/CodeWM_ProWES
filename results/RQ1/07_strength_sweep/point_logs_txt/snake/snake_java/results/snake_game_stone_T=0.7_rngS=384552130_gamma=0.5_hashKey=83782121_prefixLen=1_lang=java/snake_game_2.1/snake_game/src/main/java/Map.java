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
import java.util.List;

/**
 * Map represents the game map and handles collision detection.
 * It checks if the snake collides with the boundaries or itself.
 */
public class Map {
  private static final int BOARD_WIDTH = 600;
  private static final int BOARD_HEIGHT = 600;
  private static final int UNIT_SIZE = 25;
  
  private final int width;
  private final int height;
  private final int unitSize;

  /**
   * Constructor initializes the map with specified dimensions.
   *
   * @param width The width of the game board
   * @param height The height of the game board
   * @param unitSize The size of each unit on the board
   */
  public Map(int width, int height, int unitSize) {
    this.width = width;
    this.height = height;
    this.unitSize = unitSize;
  }

  /**
   * Checks if the snake has collided with the boundaries or itself.
   *
   * @param head The head position of the snake
   * @param body The list of points representing the snake's body
   * @return true if a collision occurred, false otherwise
   */
  public boolean checkCollision(Point head, List<Point> body) {
    // Check boundary collision
    if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
      return true;
    }
    
    // Check self collision (skip the head when checking)
    for (int i = 1; i < body.size(); i++) {
      if (body.get(i).equals(head)) {
        return true;
      }
    }
    
    return false;
  }
}