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
 * @brief Represents the food item in the snake game.
 * 
 * The Food class manages the position of the food item on the game map.
 * It provides functionality to generate new food at random locations and
 * handle the consumption of food by the snake.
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
   * @brief Generates new food at a random location on the game map.
   * 
   * This method places the food at a new random position, ensuring it
   * doesn't appear on top of the snake's body.
   */
  void generate();

  /**
   * @brief Handles the consumption of food by the snake.
   * 
   * Marks the food as consumed and prepares it for regeneration.
   * Typically called when the snake's head occupies the same position
   * as the food.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return std::pair<int, int> The x and y coordinates of the food.
   */
  std::pair<int, int> get_position() const;

  /**
   * @brief Checks if the food is currently consumed.
   * 
   * @return bool True if the food has been consumed, false otherwise.
   */
  bool is_consumed() const;

 private:
  std::pair<int, int> position_;
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_