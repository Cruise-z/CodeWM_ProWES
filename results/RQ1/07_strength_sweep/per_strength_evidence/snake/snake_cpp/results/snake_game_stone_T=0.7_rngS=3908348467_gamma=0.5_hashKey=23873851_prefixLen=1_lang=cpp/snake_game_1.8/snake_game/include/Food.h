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
#include "Map.h"
#include <random>

/**
 * @brief Food class representing the food items in the Snake game.
 * 
 * This class manages the generation and consumption of food items.
 * Food appears randomly on the game map, and when consumed by the snake,
 * it triggers the snake to grow.
 */
class Food {
 public:
  /**
   * @brief Construct a new Food object.
   * 
   * Initializes the food with a random position on the map.
   */
  Food();

  /**
   * @brief Destroy the Food object.
   * 
   * Default destructor.
   */
  ~Food() = default;

  /**
   * @brief Generate new food at a random position on the map.
   * 
   * The new food position is chosen randomly, ensuring it doesn't
   * overlap with the snake's current position.
   * 
   * @param snake The snake object to avoid overlapping with.
   * @param map The game map to generate food on.
   */
  void Generate(const Snake& snake, const Map& map);

  /**
   * @brief Consume the current food item.
   * 
   * Marks the food as consumed. After consumption, a new food item
   * should be generated.
   */
  void Consume();

  /**
   * @brief Get the current position of the food.
   * 
   * @return Point The current position of the food.
   */
  Point GetPosition() const;

  /**
   * @brief Check if food has been consumed.
   * 
   * @return true if food has been consumed, false otherwise.
   */
  bool IsConsumed() const;

 private:
  // Position of the food on the game map
  Point position_;
  
  // Flag indicating whether the food has been consumed
  bool consumed_;
  
  // Random number generator for food placement
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_