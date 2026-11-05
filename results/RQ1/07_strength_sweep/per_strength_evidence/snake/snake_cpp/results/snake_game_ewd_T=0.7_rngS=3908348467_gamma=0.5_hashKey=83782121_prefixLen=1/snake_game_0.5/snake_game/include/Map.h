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
 * The Map class defines the playing field for the Snake game. It manages
 * the map dimensions and provides functionality for drawing the game state.
 * The map establishes the boundaries within which the snake can move and
 * where food can be generated.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance with default dimensions.
   * 
   * Initializes the map with standard width and height values.
   */
  Map();

  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * @param width The width of the map in grid units
   * @param height The height of the map in grid units
   */
  Map(int width, int height);

  /**
   * @brief Draws the current state of the game map.
   * 
   * Renders the map with all game elements (snake, food) visible.
   * This method would typically output the map to console or a graphics buffer.
   */
  void Draw() const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return int The width of the map in grid units.
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return int The height of the map in grid units.
   */
  int GetHeight() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The (x, y) coordinates to check
   * @return bool True if the position is within the map, false otherwise
   */
  bool IsWithinBounds(const std::pair<int, int>& position) const;

 private:
  // Width of the game map in grid units
  int width_;
  
  // Height of the game map in grid units
  int height_;
};

#endif  // INCLUDE_MAP_H_