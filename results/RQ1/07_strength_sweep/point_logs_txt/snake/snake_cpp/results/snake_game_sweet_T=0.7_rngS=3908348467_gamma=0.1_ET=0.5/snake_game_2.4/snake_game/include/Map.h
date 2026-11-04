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
 * The map defines the playing area and provides methods for drawing
 * the game state and checking boundaries.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance with default dimensions.
   */
  Map();

  /**
   * @brief Draws the current game state on the map.
   * 
   * This method should be called to render the map with all game elements.
   */
  void draw();

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check as (x, y) coordinates.
   * @return true if the position is within the map boundaries, false otherwise.
   */
  bool IsWithinBounds(const std::pair<int, int>& position) const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return The width of the map in cells.
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return The height of the map in cells.
   */
  int GetHeight() const;

 private:
  // Width of the map in cells
  static constexpr int kDefaultWidth = 20;
  
  // Height of the map in cells
  static constexpr int kDefaultHeight = 20;
  
  // Map dimensions
  int width_;
  int height_;
};

#endif  // INCLUDE_MAP_H_