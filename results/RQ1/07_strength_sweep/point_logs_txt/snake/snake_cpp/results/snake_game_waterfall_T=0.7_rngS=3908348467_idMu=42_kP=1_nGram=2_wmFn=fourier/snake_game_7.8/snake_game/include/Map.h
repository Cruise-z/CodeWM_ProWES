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

/**
 * @brief Map class represents the game map and its boundaries.
 *
 * This class manages the game map dimensions and provides functionality
 * for drawing the map and checking boundaries.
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
   * @brief Draw the game map.
   *
   * Renders the current state of the game map, including boundaries.
   */
  void Draw();

  /**
   * @brief Check if a position is within map boundaries.
   *
   * @param x The x-coordinate to check.
   * @param y The y-coordinate to check.
   * @return true If the position is within the map boundaries.
   * @return false If the position is outside the map boundaries.
   */
  bool IsWithinBoundaries(int x, int y) const;

 private:
  /// Width of the game map
  static constexpr int kWidth = 20;
  
  /// Height of the game map
  static constexpr int kHeight = 20;
};

#endif  // INCLUDE_MAP_H_