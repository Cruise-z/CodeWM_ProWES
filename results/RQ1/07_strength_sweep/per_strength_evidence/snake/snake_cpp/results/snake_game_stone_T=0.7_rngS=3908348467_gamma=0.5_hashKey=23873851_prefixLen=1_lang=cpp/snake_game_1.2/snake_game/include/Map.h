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
 * @brief Game map that defines the boundaries and provides rendering functionality.
 * 
 * The Map class manages the game boundaries and provides methods for drawing
 * the game state. It ensures that the snake and food stay within valid coordinates.
 */
class Map {
 public:
  /**
   * @brief Construct a new Map object.
   * 
   * Initializes the game map with default dimensions.
   */
  Map();

  /**
   * @brief Destroy the Map object.
   */
  ~Map() = default;

  /**
   * @brief Draw the current game state.
   * 
   * Renders the game map, including boundaries and any game elements.
   * This is a placeholder for rendering functionality.
   */
  void draw() const;

  /**
   * @brief Get the width of the map.
   * 
   * @return int The width of the game map.
   */
  int get_width() const;

  /**
   * @brief Get the height of the map.
   * 
   * @return int The height of the game map.
   */
  int get_height() const;

  /**
   * @brief Check if a given position is within the map boundaries.
   * 
   * @param position The position to check.
   * @return true if the position is within the map, false otherwise.
   */
  bool is_within_bounds(const std::pair<int, int>& position) const;

 private:
  // Map dimensions (width and height)
  static constexpr int kDefaultWidth = 20;
  static constexpr int kDefaultHeight = 20;
  int width_;
  int height_;
};

#endif  // INCLUDE_MAP_H_