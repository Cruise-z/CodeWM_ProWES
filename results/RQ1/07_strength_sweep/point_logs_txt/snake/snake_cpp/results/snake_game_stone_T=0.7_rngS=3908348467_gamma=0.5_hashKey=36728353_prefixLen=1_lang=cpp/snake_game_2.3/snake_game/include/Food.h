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
 * @brief Represents the food item in the game.
 * 
 * The food is responsible for generating new food items at random locations
 * and managing consumption by the snake.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes food with a default position. The actual position
   * will be set by the generate method.
   */
  Food();

  /**
   * @brief Generates new food at a random valid position on the map.
   * 
   * This method places food at a location that does not collide with
   * the snake's body.
   * 
   * @param map The game map to generate food on
   * @param snake The snake to avoid when placing food
   */
  void generate(const Map& map, const Snake& snake);

  /**
   * @brief Consumes the food, marking it as eaten.
   * 
   * This method is called when the snake moves to the food's position.
   * After consumption, the food should be regenerated.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return The position of the food
   */
  Position get_position() const;

  /**
   * @brief Checks if the food has been consumed.
   * 
   * @return true if food has been consumed, false otherwise
   */
  bool is_consumed() const;

 private:
  /// The current position of the food
  Position position_;
  
  /// Flag indicating whether the food has been consumed
  bool consumed_;
  
  /// Random number generator for food placement
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_