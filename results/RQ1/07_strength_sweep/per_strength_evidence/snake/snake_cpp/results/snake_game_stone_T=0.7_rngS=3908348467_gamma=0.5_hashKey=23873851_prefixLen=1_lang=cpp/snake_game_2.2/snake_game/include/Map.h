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

/// @brief Represents the game map, including its dimensions and boundaries.
class Map {
 public:
  /// @brief Constructs a new Map with default dimensions (10x10).
  Map();

  /// @brief Constructs a new Map with specified dimensions.
  /// @param width The width of the game map.
  /// @param height The height of the game map.
  Map(int width, int height);

  /// @brief Draws the current state of the game map.
  void draw() const;

  /// @brief Gets the width of the game map.
  /// @return The width of the map.
  int get_width() const;

  /// @brief Gets the height of the game map.
  /// @return The height of the map.
  int get_height() const;

  /// @brief Checks if a given position is within the bounds of the map.
  /// @param position The x,y coordinates to check.
  /// @return True if the position is valid, false otherwise.
  bool is_valid_position(const std::pair<int, int>& position) const;

 private:
  /// @brief The width of the game map.
  int width_;

  /// @brief The height of the game map.
  int height_;
};

}  // namespace snake_game

#endif  // INCLUDE_MAP_H_