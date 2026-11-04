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
 * functionality for drawing the map. It also defines the boundaries
 * within which the snake and food can exist.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * @param width The width of the game map
   * @param height The height of the game map
   */
  Map(int width = 20, int height = 20);

  /**
   * @brief Draws the current state of the game map.
   * 
   * This method is responsible for rendering the map, including
   * boundaries and any game elements like the snake and food.
   * In a terminal-based implementation, this might print characters
   * to represent different elements.
   */
  void draw() const;

  /**
   * @brief Gets the width of the game map.
   * 
   * @return int The width of the map
   */
  int getWidth() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return int The height of the map
   */
  int getHeight() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param x The x-coordinate to check
   * @param y The y-coordinate to check
   * @return bool True if the position is within the map, false otherwise
   */
  bool isInBounds(int x, int y) const;

 private:
  // Dimensions of the game map
  int width_;
  int height_;
};

#endif  // INCLUDE_MAP_H_