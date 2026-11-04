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

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class manages the food's position and provides functionality
 * for generating new food items and consuming them.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food object.
   * 
   * Initializes the food with a default position.
   */
  Food();

  /**
   * @brief Generates a new food item at a random position.
   * 
   * Updates the food's position to a new random location on the game map.
   */
  void generate();

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the current food as consumed and prepares for generating new food.
   */
  void consume();

  /**
   * @brief Gets the x-coordinate of the food position.
   * 
   * @return int The x-coordinate of the food position
   */
  int get_x() const;

  /**
   * @brief Gets the y-coordinate of the food position.
   * 
   * @return int The y-coordinate of the food position
   */
  int get_y() const;

  /**
   * @brief Checks if food is currently available.
   * 
   * @return bool True if food is available, false otherwise
   */
  bool is_available() const;

 private:
  int x_;           ///< The x-coordinate of the food position
  int y_;           ///< The y-coordinate of the food position
  bool available_;  ///< Flag indicating if food is currently available
};

#endif  // INCLUDE_FOOD_H_