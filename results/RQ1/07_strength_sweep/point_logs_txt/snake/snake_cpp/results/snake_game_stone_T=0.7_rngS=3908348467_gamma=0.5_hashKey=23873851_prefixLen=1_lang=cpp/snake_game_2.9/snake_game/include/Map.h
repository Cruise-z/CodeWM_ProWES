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

namespace snake_game {

/**
 * @brief Represents the game map, defining boundaries and handling collision detection.
 */
class Map {
 public:
  // Type alias for position coordinates
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Map object with specified dimensions.
   * 
   * @param width The width of the map.
   * @param height The height of the map.
   */
  Map(int width = 20, int height = 20);

  /**
   * @brief Checks if a given position collides with map boundaries.
   * 
   * @param position The position to check for collisions.
   * @return True if the position is outside the map boundaries, false otherwise.
   */
  bool check_collision(const Position& position) const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return The width of the map.
   */
  int get_width() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return The height of the map.
   */
  int get_height() const;

 private:
  // Width of the game map
  int width_;
  
  // Height of the game map
  int height_;
};

}  // namespace snake_game

#endif  // INCLUDE_MAP_H_