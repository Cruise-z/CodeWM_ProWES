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

#ifndef INCLUDE_FOOD_H_
#define INCLUDE_FOOD_H_

#include <vector>
#include <cstdint>

/**
 * @brief Represents the food item in the game.
 * 
 * This class manages the food's position and provides functionality
 * for generating new food items and consuming them.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food object.
   * 
   * Initializes the food at a random position.
   */
  Food();

  /**
   * @brief Generates a new food item at a random position.
   * 
   * @param map_width The width of the game map.
   * @param map_height The height of the game map.
   */
  void generate(std::int32_t map_width, std::int32_t map_height);

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the food as consumed so that a new one can be generated.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return std::vector<std::int32_t> The x,y coordinates of the food.
   */
  const std::vector<std::int32_t>& get_position() const;

  /**
   * @brief Checks if there is currently food on the map.
   * 
   * @return true if food exists, false otherwise.
   */
  bool is_eaten() const;

 private:
  /// The position of the food on the map
  std::vector<std::int32_t> position_;
  
  /// Flag indicating whether the food has been eaten
  bool is_eaten_;
};

#endif  // INCLUDE_FOOD_H_