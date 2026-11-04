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

/// @brief Map entity class representing the game board
class Map {
 public:
  /// @brief Constructor initializes map with default dimensions
  /// @param width Width of the map (default: 20)
  /// @param height Height of the map (default: 20)
  Map(int width = 20, int height = 20);

  /// @brief Draws the current state of the map
  /// @note This is a simple text-based representation for demonstration
  void Draw() const;

  /// @brief Gets the width of the map
  /// @return Width of the map
  int GetWidth() const;

  /// @brief Gets the height of the map
  /// @return Height of the map
  int GetHeight() const;

  /// @brief Checks if a position is within the map boundaries
  /// @param pos Position to check
  /// @return True if position is within map boundaries, false otherwise
  bool IsWithinBounds(const Position& pos) const;

 private:
  /// @brief Width of the map
  int width_;

  /// @brief Height of the map
  int height_;

  /// @brief 2D grid representing the map state
  /// 0 = empty, 1 = snake, 2 = food
  std::vector<std::vector<int>> grid_;
};

#endif  // INCLUDE_MAP_H_