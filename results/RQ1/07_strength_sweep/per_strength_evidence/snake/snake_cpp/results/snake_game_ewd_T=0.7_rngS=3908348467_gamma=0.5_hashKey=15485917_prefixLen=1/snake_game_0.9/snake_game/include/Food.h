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

#include "Snake.h"  // Required for Point definition
#include <random>

/**
 * @brief Represents the food item in the game
 * 
 * The Food class manages the food's position and provides functionality
 * for generating new food items at random locations within the game map.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position. The actual position
   * should be set by calling generate() method.
   */
  Food();

  /**
   * @brief Generates food at a random position within the game map.
   * 
   * This method places the food at a random location that is not occupied
   * by the snake's body. It uses a random number generator to determine
   * the position.
   */
  void generate();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Point representing the food position
   */
  Point getPosition() const;

  /**
   * @brief Sets the position of the food.
   * 
   * @param position New position for the food
   */
  void setPosition(const Point& position);

 private:
  /// @brief The current position of the food
  Point position_;
  
  /// @brief Random number generator for food placement
  std::mt19937 rng_;
  
  /// @brief Uniform distribution for random integer generation
  std::uniform_int_distribution<int> dist_x_;
  std::uniform_int_distribution<int> dist_y_;
};

#endif  // INCLUDE_FOOD_H_