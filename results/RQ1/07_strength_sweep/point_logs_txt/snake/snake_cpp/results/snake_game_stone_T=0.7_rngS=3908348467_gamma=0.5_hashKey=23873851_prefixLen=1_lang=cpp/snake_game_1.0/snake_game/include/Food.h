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
 * The Food class manages the food's position and provides methods for
 * generating new food items and consuming them.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position or generates a new one.
   */
  Food();

  /**
   * @brief Generates a new food item at a random position.
   * 
   * This method places the food at a new location, typically avoiding
   * positions occupied by the snake.
   */
  void Generate();

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the current food as consumed, which typically triggers
   * the generation of a new food item in the next game cycle.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return std::pair<int, int> The x and y coordinates of the food.
   */
  std::pair<int, int> GetPosition() const;

  /**
   * @brief Checks if the food is currently available for consumption.
   * 
   * @return bool True if the food exists and can be consumed, false otherwise.
   */
  bool IsAvailable() const;

 private:
  // Position of the food item
  std::pair<int, int> position_;
  
  // Flag indicating whether the food is currently available
  bool is_available_;
};

#endif  // INCLUDE_FOOD_H_