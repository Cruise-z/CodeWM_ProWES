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
 * its dimensions and boundaries. It provides methods to draw the map
 * and validate positions within the game area.
 */
class Map {
 public:
  /// @brief Type alias for position coordinates
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Map instance with default dimensions.
   * 
   * Creates a map with standard dimensions of 20x20 cells.
   */
  Map();

  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * @param width Width of the map in cells
   * @param height Height of the map in cells
   */
  Map(int width, int height);

  /**
   * @brief Draws the game map.
   * 
   * Renders the map to the console or other output medium.
   * This method is primarily used for visualization during gameplay.
   */
  void Draw() const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return Width of the map in cells
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return Height of the map in cells
   */
  int GetHeight() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position Position to check
   * @return true if position is within map boundaries, false otherwise
   */
  bool IsValidPosition(const Position& position) const;

 private:
  /// @brief Width of the game map in cells
  int width_;
  
  /// @brief Height of the game map in cells
  int height_;
};

#endif  // INCLUDE_MAP_H_