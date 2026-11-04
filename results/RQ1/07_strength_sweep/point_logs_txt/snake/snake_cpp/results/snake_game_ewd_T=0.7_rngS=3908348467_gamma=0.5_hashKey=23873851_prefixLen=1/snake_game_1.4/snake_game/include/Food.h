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
 * @brief Represents the food entity in the game.
 * 
 * The Food class manages the food's position and provides methods for
 * generating new food items and consuming them when the snake eats.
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
   * @brief Generates a new food item at a random position.
   * 
   * This method places the food at a new location, typically after it has been consumed.
   */
  void generate();

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the food as eaten, which will trigger regeneration of new food.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return std::pair<int, int> The x and y coordinates of the food
   */
  std::pair<int, int> get_position() const;

  /**
   * @brief Checks if the food is currently active/visible.
   * 
   * @return bool True if the food is active, false otherwise
   */
  bool is_active() const;

 private:
  std::pair<int, int> position_;  ///< Current position of the food
  bool active_;                   ///< Flag indicating if food is currently visible
};

#endif  // INCLUDE_FOOD_H_