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
 * Food can be generated at random positions and consumed by the snake.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   */
  Food();

  /**
   * @brief Generates food at a random position on the game map.
   * @param max_x Maximum x coordinate of the map.
   * @param max_y Maximum y coordinate of the map.
   */
  void generate(int max_x, int max_y);

  /**
   * @brief Consumes the current food item.
   * This method marks the food as eaten and prepares for generating new food.
   */
  void consume();

  /**
   * @brief Checks if food has been consumed.
   * @return True if food has been consumed, false otherwise.
   */
  bool is_consumed() const;

  /**
   * @brief Gets the current position of the food.
   * @return The position of the food as (x, y).
   */
  std::pair<int, int> get_position() const;

 private:
  // Position of the food item
  std::pair<int, int> position_;
  
  // Flag indicating if the food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_