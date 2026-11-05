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
 * The Map class defines the game arena, including its dimensions and
 * provides methods for drawing the map and checking boundaries.
 */
class Map {
 public:
  /// Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Map instance with default dimensions.
   * 
   * Creates a game map with standard width and height values.
   */
  Map();

  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * @param width The width of the game map
   * @param height The height of the game map
   */
  Map(int width, int height);

  /**
   * @brief Draws the game map.
   * 
   * Renders the game map to the display/console. This method is typically
   * called each frame to update the visual representation of the game.
   */
  void Draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check
   * @return true if the position is inside the map, false otherwise
   */
  bool IsWithinBounds(const Position& position) const;

  /**
   * @brief Gets the width of the game map.
   * 
   * @return int The width of the map
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return int The height of the map
   */
  int GetHeight() const;

 private:
  /// Width of the game map
  int width_;
  
  /// Height of the game map
  int height_;
};

#endif  // INCLUDE_MAP_H_