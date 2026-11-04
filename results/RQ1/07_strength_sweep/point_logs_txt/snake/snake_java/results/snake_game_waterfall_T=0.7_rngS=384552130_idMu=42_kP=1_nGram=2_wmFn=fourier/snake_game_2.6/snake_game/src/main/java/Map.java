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
 * Map entity that handles game map and collision detection logic.
 */
public class Map {
  private static final int BOARD_WIDTH = 600;
  private static final int BOARD_HEIGHT = 600;
  private static final int UNIT_SIZE = 25;

  /**
   * Checks if the given coordinates are out of bounds or collide with itself.
   *
   * @param x the x-coordinate to check
   * @param y the y-coordinate to check
   * @return true if there is a collision, false otherwise
   */
  public boolean checkCollision(int x, int y) {
    // Check if snake hits the border
    if (x < 0 || x >= BOARD_WIDTH || y < 0 || y >= BOARD_HEIGHT) {
      return true;
    }
    
    // Collision with itself is handled in Snake class
    // This method only checks boundary collision
    return false;
  }
}