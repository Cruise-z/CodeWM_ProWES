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
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the game area, including its dimensions and boundaries.
 * It provides methods to draw the current game state and manage the map's layout.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the game map with default dimensions.
   */
  Map();

  /**
   * @brief Draws the current game state on the map.
   * 
   * This method renders the game elements (snake, food) on the map
   * according to their current positions. It provides a visual representation
   * of the game state for display purposes.
   */
  void Draw();

 private:
  // Map dimensions
  static const int kWidth = 20;
  static const int kHeight = 20;
};

#endif  // INCLUDE_MAP_H_