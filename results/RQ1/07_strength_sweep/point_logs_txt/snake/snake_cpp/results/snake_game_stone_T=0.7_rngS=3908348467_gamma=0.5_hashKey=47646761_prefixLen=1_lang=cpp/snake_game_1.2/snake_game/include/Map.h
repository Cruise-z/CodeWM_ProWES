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
#include <cstdint>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * This class handles the game map dimensions and rendering logic.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * @param width The width of the game map.
   * @param height The height of the game map.
   */
  explicit Map(std::int32_t width, std::int32_t height);

  /**
   * @brief Draws the current state of the game map.
   * 
   * Renders the map with the snake and food positioned accordingly.
   * 
   * @param snake_body The current body positions of the snake.
   * @param food_position The current position of the food.
   */
  void draw(const std::vector<std::vector<std::int32_t>>& snake_body,
            const std::vector<std::int32_t>& food_position) const;

  /**
   * @brief Gets the width of the game map.
   * 
   * @return The width of the map.
   */
  std::int32_t get_width() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return The height of the map.
   */
  std::int32_t get_height() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check as a vector [x, y].
   * @return true if the position is within the map, false otherwise.
   */
  bool is_within_bounds(const std::vector<std::int32_t>& position) const;

 private:
  // Dimensions of the game map
  std::int32_t width_;
  std::int32_t height_;
};

#endif  // INCLUDE_MAP_H_