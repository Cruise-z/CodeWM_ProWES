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
#include <vector>

namespace snake_game {

/// @brief Represents the game map boundaries and rendering functionality.
class Map {
 public:
  /// @brief Type alias for a 2D coordinate pair.
  using Position = std::pair<int, int>;

  /// @brief Type alias for a list of positions representing map obstacles.
  using Obstacles = std::vector<Position>;

  /// @brief Default constructor initializes the map with default dimensions.
  Map();

  /// @brief Draws the current state of the game map including boundaries and obstacles.
  void Draw() const;

  /// @brief Gets the width of the game map.
  /// @return The width as an integer.
  int GetWidth() const;

  /// @brief Gets the height of the game map.
  /// @return The height as an integer.
  int GetHeight() const;

  /// @brief Checks if a given position is within the map boundaries.
  /// @param position The position to check.
  /// @return True if the position is within bounds, false otherwise.
  bool IsWithinBounds(const Position& position) const;

  /// @brief Checks if a given position collides with any obstacles.
  /// @param position The position to check.
  /// @return True if the position collides with an obstacle, false otherwise.
  bool IsCollision(const Position& position) const;

  /// @brief Sets the map dimensions.
  /// @param width The new width.
  /// @param height The new height.
  void SetDimensions(int width, int height);

  /// @brief Adds an obstacle at the specified position.
  /// @param position The position to add the obstacle.
  void AddObstacle(const Position& position);

 private:
  /// @brief The width of the game map.
  int width_;

  /// @brief The height of the game map.
  int height_;

  /// @brief List of obstacle positions on the map.
  Obstacles obstacles_;

  /// @brief Default map dimensions.
  static constexpr int kDefaultWidth = 20;
  static constexpr int kDefaultHeight = 20;
};

}  // namespace snake_game

#endif  // INCLUDE_MAP_H_