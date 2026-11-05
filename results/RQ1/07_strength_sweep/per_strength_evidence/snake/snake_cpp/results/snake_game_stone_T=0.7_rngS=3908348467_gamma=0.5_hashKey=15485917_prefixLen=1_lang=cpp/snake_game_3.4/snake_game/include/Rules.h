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
   * @brief Checks if the snake has consumed the food.
   * 
   * @param snake The snake to check.
   * @param food The food to check against.
   * @return bool True if the snake's head is at the same position as the food, false otherwise.
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method determines whether the game should continue or end
   * based on collision and food consumption events.
   * 
   * @param snake The snake in the game.
   * @param food The food in the game.
   * @param game_over Reference to a boolean that will be set to true if the game should end.
   * @return bool True if the game state was updated, false otherwise.
   */
  bool UpdateGameState(Snake& snake, Food& food, bool& game_over) const;

 private:
  /// @brief Reference to the game map for boundary checks.
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_