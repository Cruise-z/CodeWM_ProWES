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

/**
 * @brief Represents the game map with boundaries.
 * 
 * The Map class defines the playing area for the snake game, including
 * its dimensions and boundary checks.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the map with specified width and height.
   * 
   * @param width The width of the map
   * @param height The height of the map
   */
  Map(int width = 20, int height = 20);

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param x The x-coordinate to check
   * @param y The y-coordinate to check
   * @return true if the position is within bounds, false otherwise
   */
  bool IsInBounds(int x, int y) const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return The width of the map
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return The height of the map
   */
  int GetHeight() const;

 private:
  int width_;   ///< The width of the game map
  int height_;  ///< The height of the game map
};

#endif  // INCLUDE_MAP_H_