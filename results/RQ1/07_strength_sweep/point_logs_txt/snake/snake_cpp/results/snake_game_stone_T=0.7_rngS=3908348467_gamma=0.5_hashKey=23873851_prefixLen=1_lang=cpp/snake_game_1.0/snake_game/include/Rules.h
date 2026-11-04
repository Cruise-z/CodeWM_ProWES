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

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <utility>

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class encapsulates all the game logic related to:
 * - Collision detection
 * - Food consumption checking
 * - Game state updates
 * 
 * This class is designed to be pure logic, with no direct dependencies
 * on I/O operations or UI rendering.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules engine with references to game components.
   * 
   * @param snake Reference to the game's snake instance
   * @param food Reference to the game's food instance
   * @param map Reference to the game's map instance
   */
  Rules(const Snake& snake, const Food& food, const Map& map);

  /**
   * @brief Checks for collisions between the snake and game boundaries or itself.
   * 
   * Determines if the snake has collided with the map boundaries or with its own body.
   * 
   * @return bool True if a collision occurred, false otherwise.
   */
  bool CheckCollision() const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines if the snake's head is currently at the same position as the food.
   * 
   * @return bool True if food has been consumed, false otherwise.
   */
  bool CheckFoodConsumption() const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method should be called after each game tick to update the game state,
   * including handling food consumption, snake growth, and game over conditions.
   * 
   * @param is_game_over Reference to a boolean flag indicating if the game is over
   * @param is_paused Reference to a boolean flag indicating if the game is paused
   */
  void UpdateGameState(bool* is_game_over, bool* is_paused) const;

 private:
  // References to game components
  const Snake& snake_;
  const Food& food_;
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_