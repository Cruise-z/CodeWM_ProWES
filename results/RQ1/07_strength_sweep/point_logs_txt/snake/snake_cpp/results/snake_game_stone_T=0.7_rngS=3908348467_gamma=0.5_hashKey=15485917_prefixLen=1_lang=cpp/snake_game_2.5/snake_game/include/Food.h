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
 * The Food class manages the position of the food item and provides
 * functionality for generating new food and handling consumption.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food at a default position.
   */
  Food();

  /**
   * @brief Generates new food at a random position on the map.
   * 
   * This method places the food at a position that is not occupied
   * by the snake's body.
   * 
   * @param snake_positions The current positions of the snake's body segments.
   * @param map_width The width of the game map.
   * @param map_height The height of the game map.
   */
  void generate(const std::vector<std::vector<std::int32_t>>& snake_positions,
                std::int32_t map_width,
                std::int32_t map_height);

  /**
   * @brief Consumes the food, marking it as eaten.
   * 
   * This method is called when the snake head occupies the same position
   * as the food. After consumption, the food should be regenerated.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return std::vector<std::int32_t> The x and y coordinates of the food.
   */
  const std::vector<std::int32_t>& get_position() const;

  /**
   * @brief Checks if the food has been consumed.
   * 
   * @return bool True if the food has been consumed, false otherwise.
   */
  bool is_consumed() const;

 private:
  // Position of the food item
  std::vector<std::int32_t> position_;
  
  // Flag indicating whether the food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_