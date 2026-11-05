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

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playing field for the Snake game, including
 * its dimensions and boundary constraints. It also provides functionality
 * for drawing the game state.
 */
class Map {
 public:
  /// @brief A coordinate pair representing a position on the game grid.
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * Initializes the game map with given width and height dimensions.
   * The map defines the playable area for the snake and food.
   * 
   * @param width The width of the game map in grid cells.
   * @param height The height of the game map in grid cells.
   */
  Map(int width = 20, int height = 20);

  /**
   * @brief Draws the current state of the game map.
   * 
   * Renders the game map including the snake and food positions.
   * This method would typically be called to display the game state
   * to the player.
   */
  void Draw() const;

  /**
   * @brief Gets the width of the game map.
   * 
   * @return int The width of the game map in grid cells.
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return int The height of the game map in grid cells.
   */
  int GetHeight() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * Validates whether a specified position lies within the playable area
   * of the game map.
   * 
   * @param position The position to check.
   * @return true if the position is within the map boundaries, false otherwise.
   */
  bool IsWithinBounds(const Position& position) const;

  /**
   * @brief Checks if a given position is occupied by the snake.
   * 
   * Determines whether a specified position is currently occupied by
   * any segment of the snake.
   * 
   * @param position The position to check.
   * @param snake_positions Vector of positions occupied by the snake.
   * @return true if the position is occupied by the snake, false otherwise.
   */
  bool IsSnakeOccupied(const Position& position, 
                       const std::vector<Position>& snake_positions) const;

 private:
  /// @brief The width of the game map in grid cells.
  int width_;

  /// @brief The height of the game map in grid cells.
  int height_;
};

#endif  // INCLUDE_MAP_H_