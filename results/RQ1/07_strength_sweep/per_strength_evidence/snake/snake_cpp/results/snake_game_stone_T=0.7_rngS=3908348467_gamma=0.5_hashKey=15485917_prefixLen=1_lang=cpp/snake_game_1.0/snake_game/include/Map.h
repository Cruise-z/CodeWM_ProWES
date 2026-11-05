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
#include <utility>

/// @brief Game map class representing the playing field
class Map {
 public:
  /// @brief Constructs a new Map instance with specified dimensions
  /// @param width The width of the map
  /// @param height The height of the map
  Map(int width = 20, int height = 20);

  /// @brief Draws the current state of the map
  void Draw() const;

  /// @brief Gets the width of the map
  /// @return The width of the map
  int GetWidth() const;

  /// @brief Gets the height of the map
  /// @return The height of the map
  int GetHeight() const;

  /// @brief Checks if a position is within the map boundaries
  /// @param position The position to check
  /// @return True if position is valid, false otherwise
  bool IsValidPosition(const std::pair<int, int>& position) const;

  /// @brief Checks if a position is occupied by the snake
  /// @param position The position to check
  /// @param snake The snake to check against
  /// @return True if position is occupied by snake, false otherwise
  bool IsSnakeOccupied(const std::pair<int, int>& position, const class Snake& snake) const;

  /// @brief Checks if a position is occupied by food
  /// @param position The position to check
  /// @param food The food to check against
  /// @return True if position is occupied by food, false otherwise
  bool IsFoodOccupied(const std::pair<int, int>& position, const class Food& food) const;

 private:
  /// @brief The width of the map
  int width_;

  /// @brief The height of the map
  int height_;

  /// @brief The grid representation of the map
  std::vector<std::vector<char>> grid_;
};

#endif  // INCLUDE_MAP_H_