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

#include <utility>

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the food's position and provides methods to
 * generate new food items and handle their consumption by the snake.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food at a default position. The actual position
   * should be set by calling generate() method.
   */
  Food();

  /**
   * @brief Generates a new food item at a random position.
   * 
   * This method places the food at a new random location on the game map,
   * ensuring it doesn't overlap with the snake's current position.
   * 
   * @param snake_head_position The current head position of the snake.
   * @param snake_body_positions The current body positions of the snake.
   */
  void generate(std::pair<int, int> snake_head_position,
                const std::vector<std::pair<int, int>>& snake_body_positions);

  /**
   * @brief Consumes the food item.
   * 
   * This method is called when the snake eats the food. It marks the food
   * as consumed and prepares it for regeneration in the next cycle.
   */
  void consume();

  /**
   * @brief Checks if the food has been consumed.
   * 
   * @return true if the food has been consumed, false otherwise.
   */
  bool is_consumed() const;

  /**
   * @brief Gets the current position of the food.
   * 
   * @return A pair representing the x and y coordinates of the food.
   */
  std::pair<int, int> get_position() const;

 private:
  // Position of the food item
  std::pair<int, int> position_;
  
  // Flag indicating whether the food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_