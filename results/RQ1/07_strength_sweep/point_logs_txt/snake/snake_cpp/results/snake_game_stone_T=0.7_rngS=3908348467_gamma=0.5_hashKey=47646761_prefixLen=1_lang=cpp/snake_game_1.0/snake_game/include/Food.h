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
#include <random>

/**
 * @brief Food entity class.
 * 
 * This class manages the food generation and consumption in the game.
 * It provides methods for generating new food at random positions and
 * consuming existing food.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a random position on the map.
   * 
   * @param map The game map where food will be placed.
   */
  explicit Food(const Map& map);

  /**
   * @brief Generates new food at a random position on the map.
   * 
   * The new food position is chosen randomly, ensuring it doesn't
   * overlap with the snake's body.
   * 
   * @param map The game map where food will be placed.
   */
  void Generate(const Map& map);

  /**
   * @brief Consumes the current food.
   * 
   * Marks the current food as consumed. After consumption, a new food
   * should be generated.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return The position of the food as a Point.
   */
  Point GetPosition() const;

  /**
   * @brief Checks if food has been consumed.
   * 
   * @return true if food has been consumed, false otherwise.
   */
  bool IsConsumed() const;

 private:
  /// The position of the food
  Point position_;
  
  /// Flag indicating if the food has been consumed
  bool consumed_;
  
  /// Random number generator for food placement
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_