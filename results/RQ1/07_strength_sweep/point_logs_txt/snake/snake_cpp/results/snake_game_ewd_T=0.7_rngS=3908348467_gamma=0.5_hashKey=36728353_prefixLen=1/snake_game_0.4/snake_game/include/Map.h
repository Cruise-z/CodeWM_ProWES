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

/// @brief Represents a point on the game grid
using Position = std::pair<int, int>;

/// @brief Game map class
class Map {
 public:
  /// @brief Construct a new Map object with specified dimensions
  /// @param width Width of the map
  /// @param height Height of the map
  explicit Map(int width = 20, int height = 20);

  /// @brief Draw the game map (placeholder for rendering logic)
  void draw() const;

  /// @brief Get the width of the map
  /// @return Map width
  int getWidth() const;

  /// @brief Get the height of the map
  /// @return Map height
  int getHeight() const;

  /// @brief Check if a position is within the map boundaries
  /// @param position Position to check
  /// @return True if position is valid, false otherwise
  bool isValidPosition(const Position& position) const;

 private:
  /// @brief Width of the game map
  int width_;

  /// @brief Height of the game map
  int height_;
};

#endif  // INCLUDE_MAP_H_