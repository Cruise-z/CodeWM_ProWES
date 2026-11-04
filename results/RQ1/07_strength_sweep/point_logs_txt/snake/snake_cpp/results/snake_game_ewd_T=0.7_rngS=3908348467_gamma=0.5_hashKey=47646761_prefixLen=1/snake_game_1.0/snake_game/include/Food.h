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
 * @brief Represents the food item in the snake game.
 * 
 * The Food class manages the generation and consumption of food items.
 * It ensures that food is placed within the game map boundaries and
 * can be consumed by the snake to grow.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food at a random position within the given map.
   * 
   * @param map The game map where food will be placed.
   */
  explicit Food(const Map& map);

  /**
   * @brief Generates new food at a random position on the map.
   * 
   * Places the food at a position that does not overlap with the snake's body.
   * 
   * @param map The game map where food will be generated.
   * @param snake The snake whose body positions should be avoided.
   */
  void Generate(const Map& map, const Snake& snake);

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the food as eaten. After consumption, the food should be regenerated.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return The position of the food as a Point.
   */
  const Point& GetPosition() const;

  /**
   * @brief Checks if food is currently available.
   * 
   * @return true if food exists and hasn't been consumed, false otherwise.
   */
  bool IsAvailable() const;

 private:
  /// The current position of the food
  Point position_;
  
  /// Whether the food is currently available for consumption
  bool available_;
  
  /// Random number generator for food placement
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_