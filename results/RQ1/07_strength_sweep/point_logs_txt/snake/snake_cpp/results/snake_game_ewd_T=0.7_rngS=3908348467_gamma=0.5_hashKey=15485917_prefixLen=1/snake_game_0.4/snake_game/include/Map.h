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

/// @brief Represents the game map/boundary
class Map {
 public:
  /// @brief Position type alias for clarity
  using Position = std::pair<int, int>;

  /// @brief Constructs a new Map with specified dimensions
  /// @param width Width of the game map
  /// @param height Height of the game map
  Map(int width, int height);

  /// @brief Draws the current state of the map
  void Draw() const;

  /// @brief Gets the width of the game map
  /// @return Width of the map
  int GetWidth() const;

  /// @brief Gets the height of the game map
  /// @return Height of the map
  int GetHeight() const;

  /// @brief Checks if a given position is within the map boundaries
  /// @param position Position to check
  /// @return True if position is inside the map, false otherwise
  bool IsWithinBounds(const Position& position) const;

  /// @brief Checks if a given position is occupied by the snake
  /// @param position Position to check
  /// @return True if position is occupied by snake, false otherwise
  bool IsSnakeOccupied(const Position& position) const;

  /// @brief Checks if a given position is occupied by food
  /// @param position Position to check
  /// @return True if position is occupied by food, false otherwise
  bool IsFoodOccupied(const Position& position) const;

 private:
  /// @brief Width of the game map
  int width_;

  /// @brief Height of the game map
  int height_;
};

#endif  // INCLUDE_MAP_H_