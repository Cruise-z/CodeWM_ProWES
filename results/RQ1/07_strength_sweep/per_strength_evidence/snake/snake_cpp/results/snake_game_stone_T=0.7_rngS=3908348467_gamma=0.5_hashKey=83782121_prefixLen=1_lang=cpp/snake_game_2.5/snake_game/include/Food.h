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
#include "Map.h"

/**
 * @brief Represents the food item in the snake game.
 * 
 * The Food class manages the food's position and generation logic.
 * It provides methods for generating new food at random positions
 * and retrieving the current food position.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position. The actual position
   * should be set by calling generate().
   */
  Food();

  /**
   * @brief Generates new food at a random valid position on the map.
   * 
   * Places the food at a position that is not occupied by the snake.
   * 
   * @param map The game map used to determine valid positions.
   */
  void generate(const Map& map);

  /**
   * @brief Gets the current position of the food.
   * 
   * @return std::pair<int, int> The x and y coordinates of the food.
   */
  std::pair<int, int> get_position() const;

  /**
   * @brief Consumes the food, typically called when the snake eats it.
   * 
   * This method marks the food as consumed, which would typically trigger
   * the generation of new food in the next game cycle.
   */
  void consume();

 private:
  std::pair<int, int> position_;  ///< The current position of the food
  bool is_eaten_;                 ///< Flag indicating if the food has been eaten
};

#endif  // INCLUDE_FOOD_H_