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

#include <cstdint>

/// @brief Represents a 2D coordinate
struct Position {
  int32_t x;
  int32_t y;
};

/// @brief Game map class representing the boundaries and grid of the game
class Map {
 public:
  /// @brief Constructs a new Map with specified width and height
  /// @param width The width of the map
  /// @param height The height of the map
  explicit Map(int32_t width = 20, int32_t height = 20);

  /// @brief Draws the game map (placeholder for rendering logic)
  void Draw() const;

  /// @brief Gets the width of the map
  int32_t GetWidth() const;

  /// @brief Gets the height of the map
  int32_t GetHeight() const;

  /// @brief Checks if a given position is within the map boundaries
  /// @param pos The position to check
  /// @return true if position is within boundaries, false otherwise
  bool IsWithinBounds(Position pos) const;

  /// @brief Checks if a given position is occupied by the snake
  /// @param pos The position to check
  /// @param snake The snake to check against
  /// @return true if position is occupied by snake, false otherwise
  bool IsOccupiedBySnake(Position pos, const class Snake& snake) const;

 private:
  /// @brief The width of the game map
  int32_t width_;

  /// @brief The height of the game map
  int32_t height_;
};

#endif  // INCLUDE_MAP_H_