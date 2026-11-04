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

#include "Snake.h"
#include <random>

/**
 * @brief Represents the food item in the game.
 * 
 * Food can be generated at random positions on the game map and consumed by the snake.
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
   * @brief Generates new food at a random position on the map.
   * 
   * Ensures the new food position does not collide with the snake's body.
   * 
   * @param snake Reference to the snake to avoid placing food on top of it
   * @param map_width Width of the game map
   * @param map_height Height of the game map
   */
  void Generate(const Snake& snake, int16_t map_width, int16_t map_height);

  /**
   * @brief Consumes the food, removing it from the game.
   * 
   * This method should be called when the snake eats the food.
   */
  void Consume();

  /**
   * @brief Checks if the food is currently active (not consumed).
   * 
   * @return true if food exists, false otherwise
   */
  bool IsConsumed() const;

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Position of the food
   */
  Point GetPosition() const;

 private:
  /// The position of the food on the game grid
  Point position_;
  
  /// Flag indicating whether the food has been consumed
  bool consumed_;
  
  /// Random number generator for food placement
  mutable std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_