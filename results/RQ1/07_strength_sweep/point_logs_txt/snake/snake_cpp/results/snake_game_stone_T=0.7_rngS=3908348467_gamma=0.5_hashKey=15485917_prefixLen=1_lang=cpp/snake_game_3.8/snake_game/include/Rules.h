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

#ifndef INCLUDE_RULES_H_
#define INCLUDE_RULES_H_

#include <utility>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements the game rules and state transitions.
 * 
 * This class contains all the business logic for the Snake game,
 * including collision detection, food consumption checks, and
 * game state management.
 */
class Rules {
 public:
  /// @brief Type alias for a position coordinate.
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Rules instance.
   * 
   * @param map The game map to enforce boundaries on.
   */
  explicit Rules(const Map& map);

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * @param snake The snake to check for collisions.
   * @return bool True if a collision occurred, false otherwise.
   */
  bool CheckCollision(const Snake& snake) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * @param snake The snake to check.
   * @param food The food to check against.
   * @return bool True if the snake head is at the same position as the food, false otherwise.
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles the core game logic updates such as:
   * - Snake growth when food is consumed
   * - Food regeneration when consumed
   * - Game over condition checking
   * 
   * @param snake The snake whose state needs updating.
   * @param food The food whose state needs updating.
   * @param should_grow Reference to a boolean indicating if the snake should grow.
   * @param should_end Reference to a boolean indicating if the game should end.
   */
  void UpdateGameState(Snake* snake, Food* food, bool* should_grow, bool* should_end) const;

 private:
  /// @brief The game map that defines boundaries.
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_