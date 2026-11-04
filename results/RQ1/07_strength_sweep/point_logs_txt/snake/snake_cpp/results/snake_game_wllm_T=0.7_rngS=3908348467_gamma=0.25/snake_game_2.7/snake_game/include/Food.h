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

// Forward declaration
struct Point;

/**
 * @brief Food entity class
 * 
 * Manages food generation and consumption within the game.
 * Handles placing food at valid positions and detecting when
 * the snake consumes food.
 */
class Food {
 public:
  /**
   * @brief Construct a new Food object
   * 
   * Initializes the food with default parameters.
   * The food position is initially invalid.
   */
  Food();

  /**
   * @brief Generate food at a random valid position
   * 
   * Places food at a random location that is not occupied by the snake.
   * The generated position is within the specified bounds.
   * 
   * @param map_min Minimum coordinate values for the map
   * @param map_max Maximum coordinate values for the map
   * @param snake Reference to the snake to avoid placing food on it
   * @return Point representing the new food position
   */
  Point Generate(const Point& map_min, const Point& map_max, const Snake& snake);

  /**
   * @brief Consume the current food
   * 
   * Marks the current food as consumed. After calling this,
   * the food position becomes invalid and needs to be regenerated.
   */
  void Consume();

  /**
   * @brief Check if food has been consumed
   * 
   * @return true if food has been consumed, false otherwise
   */
  bool IsConsumed() const;

  /**
   * @brief Get the current food position
   * 
   * @return Point representing the current food position
   */
  Point GetPosition() const;

 private:
  // Current food position
  Point position_;
  
  // Flag indicating if food has been consumed
  bool consumed_;
  
  // Random number generator for food placement
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_