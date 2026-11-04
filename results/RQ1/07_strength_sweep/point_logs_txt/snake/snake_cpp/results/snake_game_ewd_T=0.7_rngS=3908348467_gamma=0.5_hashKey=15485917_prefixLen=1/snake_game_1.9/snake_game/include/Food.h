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

class Map;

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the food's position and provides functionality
 * for generating new food items and consuming them.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position (not yet generated).
   */
  Food();

  /**
   * @brief Generates a new food item at a random valid position on the map.
   * 
   * This method places the food at a position that is not occupied by the snake.
   * 
   * @param map The game map on which to generate the food.
   */
  void generate(const Map& map);

  /**
   * @brief Consumes the food item.
   * 
   * Marks the food as consumed, typically called when the snake eats it.
   * After consumption, the food should be regenerated.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return std::pair<int, int> The x,y coordinates of the food.
   */
  std::pair<int, int> getPosition() const;

  /**
   * @brief Checks if the food is currently consumed.
   * 
   * @return bool True if the food has been consumed, false otherwise.
   */
  bool isConsumed() const;

 private:
  // Food properties
  std::pair<int, int> position_;
  bool is_consumed_;
};

#endif  // INCLUDE_FOOD_H_