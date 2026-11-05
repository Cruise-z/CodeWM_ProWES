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
#include <utility>

/**
 * @brief Represents the food item in the snake game.
 * 
 * The Food class manages the generation and consumption of food items
 * within the game environment.
 */
class Food {
 public:
  /// Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position or generates a new one.
   */
  Food();

  /**
   * @brief Generates a new food item at a random valid position.
   * 
   * Places the food item at a position that is not occupied by the snake
   * or other obstacles. The position is determined by the game map boundaries.
   */
  void Generate();

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the current food as consumed and prepares for generating a new one.
   * This method is typically called when the snake eats the food.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Position The current position of the food item
   */
  Position GetPosition() const;

  /**
   * @brief Checks if the food is currently active/visible.
   * 
   * @return true if the food is active, false otherwise
   */
  bool IsActive() const;

 private:
  /// The current position of the food item
  Position position_;
  
  /// Flag indicating whether the food is currently active
  bool active_;
  
  /// Reference to the game map for boundary checks
  const Map& map_;
};

#endif  // INCLUDE_FOOD_H_