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
#include "Snake.h"
#include <random>

/**
 * @brief Food entity class.
 * 
 * This class represents the food in the game, handling its generation
 * and consumption mechanics.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * @param map Reference to the game map to determine valid positions.
   */
  explicit Food(const Map& map);

  /**
   * @brief Generates food at a random position on the map.
   * 
   * The food is placed at a position that does not overlap with the snake's body.
   */
  void generate();

  /**
   * @brief Consumes the food, removing it from the game.
   * 
   * This method should be called when the snake eats the food.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Position of the food.
   */
  Position getPosition() const;

  /**
   * @brief Checks if food is currently present in the game.
   * 
   * @return True if food exists, false otherwise.
   */
  bool exists() const;

 private:
  // Reference to the game map
  const Map& map_;
  
  // Current position of the food
  Position position_;
  
  // Flag indicating if food is currently present
  bool exists_;
  
  // Random number generator for food placement
  std::mt19937 rng_;
  
  // Random distribution for generating positions
  std::uniform_int_distribution<int> x_dist_;
  std::uniform_int_distribution<int> y_dist_;
};

#endif  // INCLUDE_FOOD_H_