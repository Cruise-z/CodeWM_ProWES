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

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playing field for the Snake game, including
 * its dimensions and boundaries. It provides functionality for drawing
 * the map and checking if positions are within the valid game area.
 */
class Map {
 public:
  /// @brief Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Map instance with default dimensions.
   * 
   * Creates a map with standard dimensions suitable for a typical Snake game.
   */
  Map();

  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * @param width The width of the map in cells
   * @param height The height of the map in cells
   */
  Map(int width, int height);

  /**
   * @brief Draws the current state of the game map.
   * 
   * This method renders the map, typically for display purposes.
   * In a headless environment, this might be a no-op or log the state.
   */
  void Draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param pos The position to check
   * @return true if the position is within the map boundaries
   * @return false otherwise
   */
  bool IsWithinBounds(const Position& pos) const;

  /**
   * @brief Gets the dimensions of the map.
   * 
   * @return std::pair<int, int> The width and height of the map
   */
  std::pair<int, int> GetDimensions() const;

 private:
  /// @brief The width of the game map in cells
  int width_;

  /// @brief The height of the game map in cells
  int height_;
};

#endif  // INCLUDE_MAP_H_