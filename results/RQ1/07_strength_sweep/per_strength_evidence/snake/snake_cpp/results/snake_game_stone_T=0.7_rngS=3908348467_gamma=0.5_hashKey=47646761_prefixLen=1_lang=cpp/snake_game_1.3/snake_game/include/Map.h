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
 * @brief Map entity class.
 * 
 * This class represents the game map, defining its dimensions and
 * providing functionality for drawing the map.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * @param width Width of the map in cells.
   * @param height Height of the map in cells.
   */
  Map(int width = 20, int height = 20);

  /**
   * @brief Draws the current state of the map.
   * 
   * This method outputs the map to standard output, showing the snake,
   * food, and empty spaces.
   */
  void draw() const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return Width of the map in cells.
   */
  int getWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return Height of the map in cells.
   */
  int getHeight() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check.
   * @return True if position is within map boundaries, false otherwise.
   */
  bool isInBounds(const Position& position) const;

 private:
  // Map dimensions
  int width_;
  int height_;
  
  // Map representation (for future expansion)
  std::vector<std::vector<char>> grid_;
};

#endif  // INCLUDE_MAP_H_