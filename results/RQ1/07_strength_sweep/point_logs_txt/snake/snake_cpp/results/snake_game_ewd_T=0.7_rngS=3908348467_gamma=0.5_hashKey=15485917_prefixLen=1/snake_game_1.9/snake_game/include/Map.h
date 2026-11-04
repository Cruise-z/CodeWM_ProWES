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
 * its dimensions and boundaries. It provides functionality for drawing
 * the map and checking if positions are within the map boundaries.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the map with specified width and height dimensions.
   * 
   * @param width The width of the map in cells.
   * @param height The height of the map in cells.
   */
  Map(int width = 20, int height = 20);

  /**
   * @brief Draws the current state of the map.
   * 
   * This method could be used to render the map visually, although
   * in a headless environment it might just log the state or perform
   * other non-visual operations.
   */
  void draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The x,y coordinates to check.
   * @return bool True if the position is within the map, false otherwise.
   */
  bool isInBounds(const std::pair<int, int>& position) const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return int The width of the map in cells.
   */
  int getWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return int The height of the map in cells.
   */
  int getHeight() const;

 private:
  // Map dimensions
  int width_;
  int height_;
};

#endif  // INCLUDE_MAP_H_