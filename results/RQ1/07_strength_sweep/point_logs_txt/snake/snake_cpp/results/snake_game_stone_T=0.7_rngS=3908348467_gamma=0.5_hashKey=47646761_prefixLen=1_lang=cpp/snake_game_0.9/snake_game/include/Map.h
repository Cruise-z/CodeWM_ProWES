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

#ifndef INCLUDE_MAP_H_
#define INCLUDE_MAP_H_

#include <vector>
#include <utility>

/**
 * @brief Represents a point in the game grid.
 */
using Point = std::pair<int, int>;

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playing area for the snake game, including
 * its dimensions and methods for drawing the map.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * @param width The width of the map in grid cells.
   * @param height The height of the map in grid cells.
   */
  Map(int width, int height);

  /**
   * @brief Draws the current state of the map.
   * 
   * This method outputs the map to the console, showing the snake, food,
   * and boundaries. In a more advanced implementation, this could render
   * to a graphical display.
   */
  void Draw() const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return The width of the map in grid cells.
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return The height of the map in grid cells.
   */
  int GetHeight() const;

  /**
   * @brief Checks if a given point is within the map boundaries.
   * 
   * @param point The point to check.
   * @return true if the point is within the map, false otherwise.
   */
  bool IsWithinBounds(const Point& point) const;

 private:
  // Map dimensions
  int width_;
  int height_;
  
  // Map representation (could be extended for obstacles)
  std::vector<std::vector<char>> grid_;
};

#endif  // INCLUDE_MAP_H_