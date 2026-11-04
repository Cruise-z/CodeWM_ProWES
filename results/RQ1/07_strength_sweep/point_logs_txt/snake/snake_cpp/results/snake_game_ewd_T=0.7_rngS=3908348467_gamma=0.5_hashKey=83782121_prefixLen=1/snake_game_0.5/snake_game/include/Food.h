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
 * The Food class manages the position of the food item on the game map.
 * It provides methods for generating new food positions and consuming food.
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
   * @brief Generates a new random position for the food.
   * 
   * Places the food at a new location on the game map. This method is typically
   * called when the snake consumes the current food item.
   */
  void Generate();

  /**
   * @brief Consumes the food item.
   * 
   * Marks the food as consumed. This method is typically called when the snake
   * moves to the food's position.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return std::pair<int, int> The x and y coordinates of the food.
   */
  std::pair<int, int> GetPosition() const;

  /**
   * @brief Checks if the food is currently active (not consumed).
   * 
   * @return bool True if the food is active, false if it has been consumed.
   */
  bool IsActive() const;

 private:
  // Position of the food on the game map
  std::pair<int, int> position_;
  
  // Flag indicating whether the food is currently active
  bool active_;
};

#endif  // INCLUDE_FOOD_H_