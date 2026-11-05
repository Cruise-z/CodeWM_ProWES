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
 * @brief Food entity that manages the food's position and generation.
 * 
 * The Food class handles the food's position on the game map and provides
 * functionality for generating new food items and consuming existing ones.
 */
class Food {
 public:
  /**
   * @brief Construct a new Food object.
   * 
   * Initializes the food at a random position on the map.
   */
  Food();

  /**
   * @brief Destroy the Food object.
   */
  ~Food() = default;

  /**
   * @brief Generate new food at a random position.
   * 
   * Places the food at a new random location on the game map.
   * This method is typically called when the snake consumes the current food.
   */
  void generate();

  /**
   * @brief Consume the current food.
   * 
   * Marks the current food as consumed. After calling this method,
   * the next call to generate() will place new food.
   */
  void consume();

  /**
   * @brief Get the current position of the food.
   * 
   * @return std::pair<int, int> The x and y coordinates of the food.
   */
  std::pair<int, int> get_position() const;

  /**
   * @brief Check if food has been consumed.
   * 
   * @return true if the food has been consumed, false otherwise.
   */
  bool is_consumed() const;

 private:
  // Food's current position (x, y)
  std::pair<int, int> position_;
  
  // Flag indicating whether the food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_