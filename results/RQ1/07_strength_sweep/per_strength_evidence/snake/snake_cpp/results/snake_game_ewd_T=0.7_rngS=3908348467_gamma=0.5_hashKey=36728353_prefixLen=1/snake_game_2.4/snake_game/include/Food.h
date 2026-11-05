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
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the generation and consumption of food items
 * within the game map.
 */
class Food {
 public:
  /// Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position.
   */
  Food();

  /**
   * @brief Generates a new food position on the map.
   * 
   * Places the food at a random position that does not collide with
   * the snake's body.
   * 
   * @param map The game map to generate food on
   */
  void generate(const Map& map);

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the food as consumed, typically called when the snake eats it.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return The food position as a pair of integers
   */
  Position getPosition() const;

  /**
   * @brief Checks if the food is currently consumed.
   * 
   * @return true if the food has been consumed, false otherwise
   */
  bool isConsumed() const;

 private:
  /// The position of the food on the map
  Position position_;
  
  /// Flag indicating whether the food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_