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

/**
 * @brief Game rules and state transition logic
 * 
 * This class encapsulates all the game rules and state transition logic,
 * including collision detection, food consumption checks, and game state updates.
 */
class Rules {
 public:
  /**
   * @brief Checks if the snake has collided with the map boundaries or itself.
   * 
   * @param snake The snake object to check for collisions
   * @param map The game map to check against
   * @return true if a collision occurred, false otherwise
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * @param snake The snake object
   * @param food The food object
   * @return true if food was consumed, false otherwise
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles state transitions such as growing the snake after
   * consuming food, or ending the game if a collision occurs.
   * 
   * @param snake The snake object to update
   * @param food The food object to update
   * @param map The game map
   * @param game_over Reference to a boolean indicating if the game is over
   * @return true if the game state was updated successfully, false otherwise
   */
  bool UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const;

 private:
  // No private members needed for this implementation
};

#endif  // INCLUDE_RULES_H_