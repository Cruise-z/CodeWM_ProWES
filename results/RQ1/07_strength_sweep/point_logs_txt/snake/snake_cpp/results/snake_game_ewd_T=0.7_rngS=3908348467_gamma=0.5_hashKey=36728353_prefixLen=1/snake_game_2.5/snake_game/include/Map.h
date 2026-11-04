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
 * The Map class manages the dimensions of the game area and provides
 * functionality for drawing the map.
 */
class Map {
 public:
  /// Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the map with specified width and height dimensions.
   * 
   * @param width The width of the map
   * @param height The height of the map
   */
  Map(int width = 20, int height = 20);

  /**
   * @brief Gets the width of the map.
   * 
   * @return The width of the map
   */
  int getWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return The height of the map
   */
  int getHeight() const;

  /**
   * @brief Draws the current state of the map.
   * 
   * This method is responsible for rendering the map, including any
   * game elements such as the snake and food.
   */
  void draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check
   * @return true if the position is valid (within bounds), false otherwise
   */
  bool isValidPosition(const Position& position) const;

 private:
  /// The width of the game map
  int width_;
  
  /// The height of the game map
  int height_;
};

#endif  // INCLUDE_MAP_H_