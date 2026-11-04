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
#include <cstdint>

/// @brief Represents the game map and its boundaries
class Map {
 public:
  /// @brief Position on the map
  struct Position {
    std::int32_t x;
    std::int32_t y;
    
    /// @brief Equality operator for Position
    bool operator==(const Position& other) const {
      return x == other.x && y == other.y;
    }
  };

  /// @brief Construct a new Map object with specified dimensions
  /// @param width Width of the map
  /// @param height Height of the map
  explicit Map(std::uint32_t width = 20, std::uint32_t height = 20);

  /// @brief Get the width of the map
  /// @return Width of the map
  std::uint32_tGetWidth() const;

  /// @brief Get the height of the map
  /// @return Height of the map
  std::uint32_t GetHeight() const;

  /// @brief Check if a position is within the map boundaries
  /// @param position Position to check
  /// @return True if position is valid, false otherwise
  bool IsValidPosition(const Position& position) const;

  /// @brief Check if a position is occupied by the snake
  /// @param position Position to check
  /// @param snake Snake to check against
  /// @return True if position is occupied, false otherwise
  bool IsOccupied(const Position& position, const class Snake& snake) const;

  /// @brief Draw the current state of the map
  void Draw() const;

 private:
  /// @brief Width of the map
  std::uint32_t width_;

  /// @brief Height of the map
  std::uint32_t height_;

  /// @brief 2D grid representing the map state
  std::vector<std::vector<char>> grid_;
};

#endif  // INCLUDE_MAP_H_