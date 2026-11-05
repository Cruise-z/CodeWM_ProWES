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
 * The Map class defines the dimensions of the game area and provides
 * functionality to draw the map. It also enforces boundaries for the snake
 * and food entities.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * @param width The width of the map in grid units
   * @param height The height of the map in grid units
   */
  Map(int width = 20, int height = 20);

  /**
   * @brief Draws the current state of the map.
   * 
   * This method is responsible for rendering the map, including any
   * obstacles or boundaries. It's typically called during the game loop
   * to update the display.
   */
  void draw() const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return The width of the map in grid units
   */
  int getWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return The height of the map in grid units
   */
  int getHeight() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position A pair representing the x and y coordinates to check
   * @return true if the position is within the map boundaries, false otherwise
   */
  bool isInBounds(const std::pair<int, int>& position) const;

 private:
  // Width of the map in grid units
  int width_;
  
  // Height of the map in grid units
  int height_;
};

#endif  // INCLUDE_MAP_H_