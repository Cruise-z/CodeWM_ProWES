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

/// @brief Represents a point in the game grid
using Position = std::pair<int, int>;

/// @brief Game map boundaries and drawing functionality
class Map {
 public:
  /// @brief Construct a new Map object with default dimensions
  Map();

  /// @brief Draw the game map (placeholder implementation)
  void draw() const;

  /// @brief Get the width of the game map
  /// @return Width of the map
  int get_width() const;

  /// @brief Get the height of the game map
  /// @return Height of the map
  int get_height() const;

  /// @brief Check if a given position is within map boundaries
  /// @param pos Position to check
  /// @return true if position is valid, false otherwise
  bool is_valid_position(const Position& pos) const;

 private:
  /// @brief Width of the game map
  static constexpr int kDefaultWidth = 20;

  /// @brief Height of the game map
  static constexpr int kDefaultHeight = 20;

  /// @brief Width of the map
  int width_;

  /// @brief Height of the map
  int height_;
};

#endif  // INCLUDE_MAP_H_