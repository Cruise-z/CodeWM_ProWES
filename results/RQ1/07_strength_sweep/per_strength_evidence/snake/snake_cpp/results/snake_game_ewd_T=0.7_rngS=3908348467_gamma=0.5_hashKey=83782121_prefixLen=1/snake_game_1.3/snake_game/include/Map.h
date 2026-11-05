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
 * the map and checking if positions are within valid bounds.
 */
class Map {
 public:
  /// @brief Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Map instance with default dimensions.
   * 
   * Creates a map with default width and height of 20 units each.
   */
  Map();

  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * @param width Width of the map in grid units
   * @param height Height of the map in grid units
   */
  Map(int width, int height);

  /**
   * @brief Draws the current state of the game map.
   * 
   * Renders the map to the display/output, showing boundaries and any
   * game elements like the snake and food. This method would typically
   * be called during the rendering phase of the game loop.
   */
  void Draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check
   * @return true if the position is within the map boundaries, false otherwise
   */
  bool IsWithinBounds(const Position& position) const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return int The width of the map in grid units
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return int The height of the map in grid units
   */
  int GetHeight() const;

 private:
  /// @brief Width of the game map in grid units
  int width_;

  /// @brief Height of the game map in grid units
  int height_;
};

#endif  // INCLUDE_MAP_H_