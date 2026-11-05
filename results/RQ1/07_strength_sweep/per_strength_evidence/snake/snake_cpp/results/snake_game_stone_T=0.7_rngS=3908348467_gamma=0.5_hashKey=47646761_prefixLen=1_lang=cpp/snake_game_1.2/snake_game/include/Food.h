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
 * This class handles the generation and consumption of food items
 * that the snake can eat to grow.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position.
   */
  Food();

  /**
   * @brief Generates new food at a random position.
   * 
   * Places the food at a new random location on the game map,
   * ensuring it doesn't overlap with the snake's body.
   * 
   * @param snake_body The current body positions of the snake.
   * @param map_width The width of the game map.
   * @param map_height The height of the game map.
   */
  void generate(const std::vector<std::vector<std::int32_t>>& snake_body,
                std::int32_t map_width,
                std::int32_t map_height);

  /**
   * @brief Consumes the food and returns its position.
   * 
   * Marks the food as consumed and returns its position.
   * After consumption, the food should be regenerated.
   * 
   * @return The position of the consumed food as a vector [x, y].
   */
  std::vector<std::int32_t> consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return The position of the food as a vector [x, y].
   */
  const std::vector<std::int32_t>& get_position() const;

  /**
   * @brief Checks if food has been consumed.
   * 
   * @return true if food has been consumed, false otherwise.
   */
  bool is_consumed() const;

 private:
  // Position of the food as [x, y]
  std::vector<std::int32_t> position_;
  
  // Flag indicating if food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_