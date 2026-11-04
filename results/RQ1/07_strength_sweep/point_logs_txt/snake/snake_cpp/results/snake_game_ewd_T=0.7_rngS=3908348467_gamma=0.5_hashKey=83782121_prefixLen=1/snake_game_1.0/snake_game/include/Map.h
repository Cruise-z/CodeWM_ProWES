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
 * The Map class defines the playing field for the snake game, including
 * its dimensions and boundaries. It provides methods to draw the map
 * and check if positions are within the valid game area.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance with default dimensions.
   * 
   * Creates a map with standard width and height suitable for a typical
   * snake game setup.
   */
  Map();

  /**
   * @brief Draws the current game map.
   * 
   * This method renders the map to the display or output stream.
   * In a console-based implementation, this might print the map characters.
   */
  void Draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The (x, y) coordinates to check.
   * @return bool True if the position is valid (within boundaries), false otherwise.
   */
  bool IsValidPosition(const std::pair<int, int>& position) const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return int The width of the game map in cells.
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return int The height of the game map in cells.
   */
  int GetHeight() const;

 private:
  // Width of the game map in cells
  static constexpr int kDefaultWidth = 20;
  
  // Height of the game map in cells
  static constexpr int kDefaultHeight = 20;
  
  // Map dimensions
  int width_;
  int height_;
};

#endif  // INCLUDE_MAP_H_