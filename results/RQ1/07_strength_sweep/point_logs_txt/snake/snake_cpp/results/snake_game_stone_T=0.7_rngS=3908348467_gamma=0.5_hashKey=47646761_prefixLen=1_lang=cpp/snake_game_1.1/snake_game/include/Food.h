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
   * Initializes the food with a random position on the map.
   * 
   * @param map The game map where food will be placed.
   */
  explicit Food(const Map& map);

  /**
   * @brief Generates new food at a random position on the map.
   * 
   * This method places food at a location that does not overlap with
   * any existing snake segments.
   * 
   * @param map The game map where food will be generated.
   */
  void Generate(const Map& map);

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the current food as consumed and prepares for generating
   * a new food item.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return The coordinates of the food item.
   */
  const Point& GetPosition() const;

  /**
   * @brief Checks if food has been consumed.
   * 
   * @return True if food has been consumed, false otherwise.
   */
  bool IsConsumed() const;

 private:
  // The current position of the food
  Point position_;
  
  // Flag indicating whether the food has been consumed
  bool consumed_;
  
  // Random number generator for food placement
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_