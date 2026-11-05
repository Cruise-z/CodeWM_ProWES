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

#include <random>
#include "Map.h"

/**
 * @brief Represents the food item in the game.
 * 
 * The food can be generated at random positions on the map and consumed
 * by the snake. When consumed, it triggers the snake to grow.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food at a random position on the map.
   * 
   * @param map The game map on which the food will be placed.
   */
  explicit Food(const Map& map);

  /**
   * @brief Generates new food at a random position on the map.
   * 
   * The new food position is chosen randomly, ensuring it does not
   * overlap with the snake's current body positions.
   * 
   * @param map The game map on which to place the food.
   */
  void generate(const Map& map);

  /**
   * @brief Consumes the food.
   * 
   * Marks the food as consumed. After consumption, the food should be
   * regenerated at a new location.
   */
  void consume();

  /**
   * @brief Checks if the food has been consumed.
   * 
   * @return true if the food has been consumed, false otherwise.
   */
  bool is_consumed() const;

  /**
   * @brief Gets the current position of the food.
   * 
   * @return The position of the food on the map.
   */
  Position get_position() const;

 private:
  /// The current position of the food
  Position position_;
  
  /// Flag indicating whether the food has been consumed
  bool consumed_;
  
  /// Random number generator for food placement
  std::mt19937 rng_;
  
  /// Random device for seeding the generator
  std::random_device rd_;
};

#endif  // INCLUDE_FOOD_H_