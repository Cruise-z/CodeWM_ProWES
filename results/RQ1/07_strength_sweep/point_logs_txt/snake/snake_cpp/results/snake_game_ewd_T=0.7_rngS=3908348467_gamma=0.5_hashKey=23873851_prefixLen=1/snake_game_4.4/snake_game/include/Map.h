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

/// @brief Represents the game map that defines boundaries and layout.
class Map {
 public:
  /// @brief Default constructor initializes map with default dimensions.
  Map();

  /// @brief Draws the current game map, including boundaries and any game elements.
  void Draw() const;

  /// @brief Gets the width of the game map.
  /// @return The width of the map.
  int GetWidth() const;

  /// @brief Gets the height of the game map.
  /// @return The height of the map.
  int GetHeight() const;

  /// @brief Checks if a given position is within the map boundaries.
  /// @param position The position to check.
  /// @return True if the position is within the map, false otherwise.
  bool IsWithinBounds(const std::pair<int, int>& position) const;

  /// @brief Checks if a given position is valid for placing food (not on snake).
  /// @param position The position to check.
  /// @param snake_segments The segments of the snake to avoid.
  /// @return True if the position is valid for food, false otherwise.
  bool IsValidFoodPosition(
      const std::pair<int, int>& position,
      const std::vector<std::pair<int, int>>& snake_segments) const;

 private:
  /// @brief Width of the game map.
  static constexpr int kDefaultWidth = 20;
  
  /// @brief Height of the game map.
  static constexpr int kDefaultHeight = 20;
  
  /// @brief Width of the game map.
  int width_;
  
  /// @brief Height of the game map.
  int height_;
};

}  // namespace snake_game

#endif  // INCLUDE_MAP_H_