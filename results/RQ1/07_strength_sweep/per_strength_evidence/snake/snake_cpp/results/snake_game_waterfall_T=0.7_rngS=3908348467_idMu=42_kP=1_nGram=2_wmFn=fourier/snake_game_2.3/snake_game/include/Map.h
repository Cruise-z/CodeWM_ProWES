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
 * @brief Map class represents the game map and its boundaries.
 *
 * This class manages the dimensions of the game map and provides
 * methods for drawing the map and checking boundaries.
 */
class Map {
 public:
  /**
   * @brief Construct a new Map object.
   *
   * Initializes the map with default dimensions.
   */
  Map();

  /**
   * @brief Construct a new Map object with specified dimensions.
   *
   * @param width The width of the map.
   * @param height The height of the map.
   */
  Map(int width, int height);

  /**
   * @brief Draw the game map.
   *
   * Renders the map to the display or output stream.
   */
  void Draw() const;

  /**
   * @brief Get the width of the map.
   *
   * @return int The width of the map.
   */
  int GetWidth() const;

  /**
   * @brief Get the height of the map.
   *
   * @return int The height of the map.
   */
  int GetHeight() const;

  /**
   * @brief Check if a given position is within the map boundaries.
   *
   * @param x The x coordinate to check.
   * @param y The y coordinate to check.
   * @return true if the position is within the map boundaries.
   * @return false if the position is outside the map boundaries.
   */
  bool IsWithinBounds(int x, int y) const;

 private:
  /// The width of the game map
  int width_;

  /// The height of the game map
  int height_;
};

#endif  // INCLUDE_MAP_H_