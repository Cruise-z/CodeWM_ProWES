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

#include "Snake.h"  // Include Snake to access Position type

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the position of the food item and provides
 * functionality for generating new food and handling consumption.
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
   * @brief Generates new food at a random position.
   * 
   * This method places the food at a new location on the game map,
   * ensuring it doesn't appear on top of the snake.
   */
  void generate();

  /**
   * @brief Handles the consumption of food by the snake.
   * 
   * This method is called when the snake moves onto the food position.
   * It marks the food as consumed and prepares for generating new food.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Position The coordinates of the food item.
   */
  Position get_position() const;

  /**
   * @brief Sets the position of the food.
   * 
   * @param pos The new position for the food.
   */
  void set_position(const Position& pos);

  /**
   * @brief Checks if the food has been consumed.
   * 
   * @return true if the food has been consumed, false otherwise.
   */
  bool is_consumed() const;

 private:
  /// The position of the food on the game map
  Position position_;
  
  /// Flag indicating whether the food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_