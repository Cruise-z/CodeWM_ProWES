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
#include <utility>

namespace snake_game {

/**
 * @brief Represents the food entity in the game, handling generation and consumption.
 */
class Food {
 public:
  // Type alias for position coordinates
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Food object with default initial state.
   */
  Food();

  /**
   * @brief Generates new food at a random position on the map, avoiding snake body.
   * 
   * @param map The game map to generate food on.
   * @param snake The snake to avoid when generating food.
   */
  void generate(const Map& map, const Snake& snake);

  /**
   * @brief Consumes the food, typically called when snake head intersects with food position.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return The food position as a pair of integers.
   */
  Position get_position() const;

  /**
   * @brief Checks if food is currently present (not consumed).
   * 
   * @return True if food exists, false otherwise.
   */
  bool is_active() const;

  /**
   * @brief Sets the position of the food.
   * 
   * @param position The new position for the food.
   */
  void set_position(const Position& position);

 private:
  // Position of the food on the game map
  Position position_;
  
  // Flag indicating whether food is currently active (visible and consumable)
  bool is_active_;
};

}  // namespace snake_game

#endif  // INCLUDE_FOOD_H_