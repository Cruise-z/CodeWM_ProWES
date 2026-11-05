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
 * @brief Represents the food entity in the game.
 * 
 * The Food class handles the generation and consumption of food items
 * within the game map.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * @param map The game map where food will be generated.
   */
  explicit Food(const Map& map);

  /**
   * @brief Generates new food at a random position on the map.
   * 
   * This method places food at a location that does not collide with
   * the snake's current position or other obstacles.
   * 
   * @param snake The snake whose position should be avoided when generating food.
   */
  void Generate(const Snake& snake);

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the current food as eaten and prepares for generating new food.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return The position of the food as a Point.
   */
  Point GetPosition() const;

  /**
   * @brief Checks if there is currently food on the map.
   * 
   * @return true if food exists, false otherwise.
   */
  bool IsEaten() const;

 private:
  // The game map where food is placed
  const Map& map_;
  
  // Current food position
  Point position_;
  
  // Flag indicating whether food has been consumed
  bool is_eaten_;
  
  // Random number generator for food placement
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_