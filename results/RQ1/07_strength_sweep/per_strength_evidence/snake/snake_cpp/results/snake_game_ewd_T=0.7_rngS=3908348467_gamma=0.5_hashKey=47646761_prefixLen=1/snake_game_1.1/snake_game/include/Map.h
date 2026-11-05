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
 * The Map class defines the playing field for the snake game, including
 * its dimensions and boundary constraints. It provides methods for drawing
 * the map and checking if positions are within valid bounds.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance with default dimensions.
   * 
   * Creates a game map with standard width and height suitable for
   * typical snake gameplay. The map is initialized with fixed boundaries.
   */
  Map();

  /**
   * @brief Constructs a new Map instance with custom dimensions.
   * 
   * Creates a game map with specified width and height.
   * 
   * @param width The width of the map in grid cells.
   * @param height The height of the map in grid cells.
   */
  Map(int width, int height);

  /**
   * @brief Draws the current state of the game map.
   * 
   * Renders the map with its boundaries and any active game elements
   * such as the snake and food. This method is typically called during
   * the game loop to display the current game state.
   */
  void Draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * Validates whether the specified coordinates fall within the valid
   * playing area of the map.
   * 
   * @param position The (x, y) coordinates to check.
   * @return true if position is within map boundaries, false otherwise.
   */
  bool IsWithinBounds(const std::pair<int, int>& position) const;

  /**
   * @brief Gets the width of the game map.
   * 
   * Returns the horizontal dimension of the game map in grid cells.
   * 
   * @return int Width of the map.
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * Returns the vertical dimension of the game map in grid cells.
   * 
   * @return int Height of the map.
   */
  int GetHeight() const;

 private:
  // Width of the game map in grid cells
  int width_;
  
  // Height of the game map in grid cells
  int height_;
};

#endif  // INCLUDE_MAP_H_