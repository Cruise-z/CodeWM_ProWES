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
#include <iostream>

// Forward declaration to avoid circular dependency
struct Position {
  int x;
  int y;
  
  Position() : x(0), y(0) {}
  Position(int x, int y) : x(x), y(y) {}
};

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class manages the dimensions of the game area and provides
 * functionality for drawing the map. It ensures the snake and food
 * stay within valid bounds.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the map with default dimensions.
   */
  Map();

  /**
   * @brief Draws the current state of the game map.
   * 
   * This method outputs the visual representation of the map to the console,
   * showing the snake, food, and boundaries.
   */
  void draw() const;

  /**
   * @brief Gets the width of the game map.
   * 
   * @return int The width of the map in cells.
   */
  int get_width() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return int The height of the map in cells.
   */
  int get_height() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param pos The position to check.
   * @return true if the position is inside the map, false otherwise.
   */
  bool is_within_bounds(const Position& pos) const;

 private:
  /// Width of the game map in cells
  static constexpr int kDefaultWidth = 20;
  
  /// Height of the game map in cells
  static constexpr int kDefaultHeight = 20;
  
  /// The width of the map
  int width_;
  
  /// The height of the map
  int height_;
};

#endif  // INCLUDE_MAP_H_