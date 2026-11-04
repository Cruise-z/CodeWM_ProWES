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
 * functionality for drawing the game state. It also handles boundary
 * checks for the snake and food positions.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the game map with default dimensions (20x20).
   */
  Map();

  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * @param width The width of the game map.
   * @param height The height of the game map.
   */
  Map(int width, int height);

  /**
   * @brief Draws the current state of the game map.
   * 
   * This method renders the game elements (snake, food) on the map.
   * In a terminal-based implementation, this might print ASCII characters.
   */
  void Draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check.
   * @return true if the position is within the map, false otherwise.
   */
  bool IsWithinBounds(std::pair<int, int> position) const;

  /**
   * @brief Gets the width of the game map.
   * 
   * @return int The width of the map.
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return int The height of the map.
   */
  int GetHeight() const;

 private:
  // Map dimensions
  int width_;
  int height_;
};

#endif  // INCLUDE_MAP_H_