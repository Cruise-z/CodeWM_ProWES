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
 * The Food class manages the position of the food item and provides
 * functionality for generating new food at random locations on the map.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position. The actual position
   * should be set by calling Generate().
   */
  Food();

  /**
   * @brief Generates new food at a random location on the map.
   * 
   * This method places the food at a random position that is not occupied
   * by the snake. The exact implementation of random placement is left
   * to the concrete class.
   */
  void Generate();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return std::pair<int, int> The x,y coordinates of the food.
   */
  std::pair<int, int> GetPosition() const;

  /**
   * @brief Checks if the food has been consumed.
   * 
   * @return bool True if the food has been consumed, false otherwise.
   */
  bool IsConsumed() const;

  /**
   * @brief Marks the food as consumed.
   * 
   * This method should be called when the snake eats the food.
   */
  void Consume();

 private:
  /// The current position of the food
  std::pair<int, int> position_;
  
  /// Flag indicating whether the food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_