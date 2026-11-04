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
 * The Food class manages the food's position and provides methods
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
   * This method places the food at a new location, ensuring it doesn't
   * appear on top of the snake's body.
   * 
   * @param snake_head The current head position of the snake.
   * @param snake_body The current body positions of the snake.
   */
  void generate(const std::pair<int, int>& snake_head,
                const std::vector<std::pair<int, int>>& snake_body);

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the food as consumed, which typically triggers the generation
   * of a new food item in the next game cycle.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return A pair representing the x and y coordinates of the food.
   */
  const std::pair<int, int>& get_position() const;

  /**
   * @brief Checks if the food has been consumed.
   * 
   * @return True if the food has been consumed, false otherwise.
   */
  bool is_consumed() const;

 private:
  // Position of the food item (x, y coordinates)
  std::pair<int, int> position_;
  
  // Flag indicating whether the food has been consumed
  bool consumed_;
  
  // Default food position
  static constexpr int kDefaultFoodX = 5;
  static constexpr int kDefaultFoodY = 5;
};

#endif  // INCLUDE_FOOD_H_