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
#include <vector>

/**
 * @brief Game rules and state transition manager.
 * 
 * This class implements the core game rules including collision detection,
 * food consumption checks, and game state updates. It provides methods to
 * determine if game events occur and manage the overall game logic flow.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules engine with default settings.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * This method determines if the snake's head position is invalid due to
   * either hitting its own body or going out of map bounds.
   * 
   * @param snake The snake to check for collisions.
   * @param map The game map to check against.
   * @return true if a collision occurred, false otherwise.
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines whether the snake's head is currently at the same position
   * as the food.
   * 
   * @param snake The snake to check.
   * @param food The food to check against.
   * @return true if the snake has consumed the food, false otherwise.
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles state transitions such as growing the snake when
   * food is consumed and setting game over conditions when collisions occur.
   * 
   * @param snake The snake whose state may change.
   * @param food The food whose state may change.
   * @param map The game map (used for boundary checks).
   * @param game_over Reference to a boolean flag indicating if the game is over.
   */
  void UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const;

 private:
  // No private members required for current implementation
};

#endif  // INCLUDE_RULES_H_