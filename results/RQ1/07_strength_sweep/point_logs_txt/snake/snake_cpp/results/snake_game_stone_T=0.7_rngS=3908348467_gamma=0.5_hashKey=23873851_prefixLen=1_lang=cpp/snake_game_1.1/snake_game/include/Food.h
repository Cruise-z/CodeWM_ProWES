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
 * @brief Represents the food item in the Snake game.
 * 
 * The Food class manages the position of the food item and provides
 * functionality for generating new food positions and consuming food.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food at a random position on the game map.
   */
  Food();

  /**
   * @brief Generates a new position for the food.
   * 
   * This method places the food at a new random location on the game map,
   * ensuring it doesn't overlap with the snake's current position.
   * 
   * @param snake_position The current position of the snake's head.
   * @param snake_body The current body segments of the snake.
   */
  void Generate(std::pair<int, int> snake_position,
                const std::vector<std::pair<int, int>>& snake_body);

  /**
   * @brief Consumes the food and returns its position.
   * 
   * This method marks the food as consumed and returns its position.
   * After consumption, the food should be regenerated.
   * 
   * @return std::pair<int, int> The position where the food was consumed.
   */
  std::pair<int, int> Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return std::pair<int, int> The x and y coordinates of the food.
   */
  std::pair<int, int> GetPosition() const;

 private:
  // Food's current position
  std::pair<int, int> position_;
};

#endif  // INCLUDE_FOOD_H_