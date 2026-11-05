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

#include <utility>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class manages the dimensions of the game area and provides
 * methods for drawing the game elements on the map. It ensures that
 * the snake and food stay within the valid game boundaries.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map object with default dimensions.
   * 
   * Initializes the game map with standard width and height values.
   */
  Map();

  /**
   * @brief Draws the current state of the game map.
   * 
   * This method renders the game elements (snake, food) on the map.
   * In a console-based implementation, this might print the map to stdout.
   */
  void draw();

  /**
   * @brief Gets the width of the game map.
   * 
   * @return int The width of the game map in cells.
   */
  int get_width() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return int The height of the game map in cells.
   */
  int get_height() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param x The x-coordinate to check.
   * @param y The y-coordinate to check.
   * @return bool True if the position is within the map boundaries, false otherwise.
   */
  bool is_within_bounds(int x, int y) const;

  /**
   * @brief Checks if a given position is valid for placing food.
   * 
   * This method ensures that food cannot be placed on top of the snake.
   * 
   * @param x The x-coordinate to check.
   * @param y The y-coordinate to check.
   * @return bool True if the position is valid for food placement, false otherwise.
   */
  bool is_valid_food_position(int x, int y) const;

 private:
  /// @brief The width of the game map in cells
  static const int kDefaultWidth_;
  
  /// @brief The height of the game map in cells
  static const int kDefaultHeight_;
  
  /// @brief The current width of the game map
  int width_;
  
  /// @brief The current height of the game map
  int height_;
};

#endif  // INCLUDE_MAP_H_