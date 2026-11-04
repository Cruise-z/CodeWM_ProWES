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

namespace snake_game {

/// @brief Represents the game map boundaries
class Map {
 public:
  /// @brief Position type alias
  using Position = std::pair<int, int>;

  /// @brief Construct a new Map object with default dimensions
  Map();

  /// @brief Construct a new Map object with specified width and height
  /// @param width Width of the map
  /// @param height Height of the map
  Map(int width, int height);

  /// @brief Get the width of the map
  /// @return Map width
  int get_width() const;

  /// @brief Get the height of the map
  /// @return Map height
  int get_height() const;

  /// @brief Check if a position is within map boundaries
  /// @param pos Position to check
  /// @return true if position is valid, false otherwise
  bool is_valid_position(const Position& pos) const;

  /// @brief Draw the map (placeholder for rendering functionality)
  void draw() const;

 private:
  /// @brief Map width
  int width_;

  /// @brief Map height
  int height_;
};

}  // namespace snake_game

#endif  // INCLUDE_MAP_H_