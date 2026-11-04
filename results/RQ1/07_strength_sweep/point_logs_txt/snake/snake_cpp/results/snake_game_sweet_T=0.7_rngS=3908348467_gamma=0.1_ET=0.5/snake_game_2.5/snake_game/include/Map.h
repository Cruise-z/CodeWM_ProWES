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
 * The map defines the playing area and provides functionality for drawing
 * the game state and checking boundaries.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance with default dimensions.
   */
  Map();

  /**
   * @brief Draws the current game state on the map.
   * 
   * This method is responsible for rendering the map, including the snake,
   * food, and any other game elements.
   */
  void draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check as a pair of integers (x, y).
   * @return True if the position is within bounds, false otherwise.
   */
  bool is_within_bounds(std::pair<int, int> position) const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return The width as an integer.
   */
  int get_width() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return The height as an integer.
   */
  int get_height() const;

 private:
  /// The width of the game map
  static constexpr int kDefaultWidth = 20;
  
  /// The height of the game map
  static constexpr int kDefaultHeight = 20;
  
  /// The width of the map
  int width_;
  
  /// The height of the map
  int height_;
};

#endif  // INCLUDE_MAP_H_