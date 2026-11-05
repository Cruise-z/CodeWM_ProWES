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
 * The Food class manages the food's position and provides functionality
 * for generating new food items and consuming them.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position.
   */
  Food();

  /**
   * @brief Generates a new food item at a random position.
   * 
   * Places the food at a valid position on the game map that doesn't
   * overlap with the snake's body.
   * 
   * @param map_width Width of the game map
   * @param map_height Height of the game map
   */
  void generate(int map_width, int map_height);

  /**
   * @brief Consumes the food item.
   * 
   * Marks the food as consumed. Typically called when the snake
   * moves to the food's position.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return A pair representing the x and y coordinates of the food
   */
  std::pair<int, int> get_position() const;

  /**
   * @brief Checks if the food is currently active (not consumed).
   * 
   * @return true if the food is active, false otherwise
   */
  bool is_active() const;

  /**
   * @brief Sets the position of the food.
   * 
   * @param position The new food position as a pair (x, y)
   */
  void set_position(std::pair<int, int> position);

 private:
  /// @brief The current position of the food
  std::pair<int, int> position_;
  
  /// @brief Flag indicating whether the food is currently active
  bool is_active_;
};

#endif  // INCLUDE_FOOD_H_