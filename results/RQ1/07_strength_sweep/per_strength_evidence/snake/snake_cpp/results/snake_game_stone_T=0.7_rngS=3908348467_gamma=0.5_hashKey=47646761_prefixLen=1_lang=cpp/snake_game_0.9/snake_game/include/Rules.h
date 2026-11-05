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
#include "Map.h"
#include <vector>

/**
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining game state,
 * detecting collisions, and handling food consumption events.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * @param snake The snake to check for collisions.
   * @param map The game map to check against.
   * @return true if a collision occurred, false otherwise.
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * @param snake The snake to check for food consumption.
   * @param food The food item to check against.
   * @return true if the snake's head is at the same position as the food, false otherwise.
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method determines whether the game should continue or end based on
   * collision detection and other game rules.
   * 
   * @param snake The current snake state.
   * @param food The current food state.
   * @param map The game map.
   * @param game_over Reference to a boolean that will be set to true if the game should end.
   * @return true if the game state was updated, false otherwise.
   */
  bool UpdateGameState(const Snake& snake, const Food& food, const Map& map, bool& game_over) const;

 private:
  // No private members required for current implementation
};

#endif  // INCLUDE_RULES_H_