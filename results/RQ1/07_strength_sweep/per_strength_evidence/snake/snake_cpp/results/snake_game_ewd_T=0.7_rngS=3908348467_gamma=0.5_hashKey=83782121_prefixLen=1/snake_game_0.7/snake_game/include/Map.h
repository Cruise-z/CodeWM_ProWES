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

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playing field for the Snake game. It manages
 * the dimensions of the map and provides functionality for drawing the game
 * world. It also helps determine valid positions within the game boundaries.
 */
class Map {
 public:
  // Constants for map dimensions
  static constexpr int kDefaultWidth = 20;
  static constexpr int kDefaultHeight = 20;
  
  /**
   * @brief Constructs a new Map instance with default dimensions.
   * 
   * Creates a game map with standard width and height.
   */
  Map();

  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * Creates a game map with custom width and height.
   * 
   * @param width Width of the map in cells
   * @param height Height of the map in cells
   */
  Map(int width, int height);

  /**
   * @brief Draws the current state of the game map.
   * 
   * Renders the game map to the console or other output device.
   * This method is typically called each frame to update the display.
   */
  void Draw() const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return int The width of the map in cells.
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return int The height of the map in cells.
   */
  int GetHeight() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param x X coordinate to check
   * @param y Y coordinate to check
   * @return bool True if position is valid, false otherwise
   */
  bool IsValidPosition(int x, int y) const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position Position to check as [x, y] vector
   * @return bool True if position is valid, false otherwise
   */
  bool IsValidPosition(const std::vector<int>& position) const;

 private:
  // Map dimensions
  int width_;
  int height_;
  
  // Default map size
  static constexpr int kDefaultMapSize = 20;
};

#endif  // INCLUDE_MAP_H_