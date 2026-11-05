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
#include <iostream>

/**
 * @brief Represents the game map boundaries and dimensions.
 * 
 * The Map class defines the playing area for the snake game, including
 * width and height dimensions. It provides methods for drawing the map
 * and checking boundary conditions.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the map with specified width and height dimensions.
   * 
   * @param width The width of the map (default: 20)
   * @param height The height of the map (default: 20)
   */
  explicit Map(int width = 20, int height = 20);

  /**
   * @brief Draws the current state of the map.
   * 
   * This method outputs the map representation to the console, showing
   * the boundaries and any game elements (snake, food) present.
   */
  void draw() const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return The width of the map
   */
  int get_width() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return The height of the map
   */
  int get_height() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check
   * @return true if the position is inside the map, false otherwise
   */
  bool is_inside(const Position& position) const;

 private:
  /// The width of the game map
  int width_;
  
  /// The height of the game map
  int height_;
  
  /// The map grid represented as a 2D vector of characters
  std::vector<std::vector<char>> grid_;
};

#endif  // INCLUDE_MAP_H_