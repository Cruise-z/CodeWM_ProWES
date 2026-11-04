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

#include "Map.h"

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class handles the generation and consumption of food items.
 * It manages the food's position on the game map and provides methods
 * for generating new food and consuming existing food.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position. The actual position
   * will be set when generate() is called.
   */
  Food();

  /**
   * @brief Generates new food at a random valid position.
   * 
   * Places the food at a random location on the game map that is not
   * occupied by the snake. This method should be called when food needs
   * to be replenished, such as after consumption.
   */
  void generate();

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the current food as consumed. This typically happens when
   * the snake moves to the food's position. After consumption, the food
   * should be regenerated.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Position The coordinates where the food is currently located.
   */
  Position get_position() const;

  /**
   * @brief Checks if food is currently active/visible.
   * 
   * @return bool True if the food is active and can be consumed, false otherwise.
   */
  bool is_active() const;

 private:
  Position position_;  ///< The current position of the food
  bool active_;        ///< Whether the food is currently active/visible
};

#endif  // INCLUDE_FOOD_H_