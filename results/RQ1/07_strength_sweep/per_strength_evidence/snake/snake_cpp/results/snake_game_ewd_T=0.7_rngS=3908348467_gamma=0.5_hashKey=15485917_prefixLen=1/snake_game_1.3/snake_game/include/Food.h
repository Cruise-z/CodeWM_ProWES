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
 * @brief Food entity in the game
 * 
 * This class represents the food item in the snake game, handling its position
 * and generation logic.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food at a random position on the map.
   */
  Food();

  /**
   * @brief Generates new food at a random position on the map.
   * 
   * Ensures the new food position does not overlap with the snake's body.
   * 
   * @param snake The snake object to avoid overlapping with
   * @param map The game map to generate food on
   */
  void Generate(const Snake& snake, const Map& map);

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Point representing the food's position
   */
  Point GetPosition() const;

  /**
   * @brief Sets the food's position.
   * 
   * @param position The new position for the food
   */
  void SetPosition(const Point& position);

 private:
  /// @brief The current position of the food
  Point position_;
  
  /// @brief Random number generator for food placement
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_