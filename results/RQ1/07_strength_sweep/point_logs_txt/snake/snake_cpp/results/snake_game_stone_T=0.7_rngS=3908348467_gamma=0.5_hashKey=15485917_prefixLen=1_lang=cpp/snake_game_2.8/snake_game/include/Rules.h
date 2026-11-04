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
 * @brief Encapsulates the game rules and state transitions.
 * 
 * This class handles all the business logic related to game rules,
 * including collision detection, food consumption checks, and
 * updating the game state based on these rules.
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
   * @return True if a collision occurred, false otherwise.
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * @param snake The snake to check.
   * @param food The food to check against.
   * @return True if food was consumed, false otherwise.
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
   * @param map The game map.
   * @param is_game_over Reference to a boolean indicating game over state.
   * @return True if the game state was updated, false otherwise.
   */
  bool UpdateGameState(const Snake& snake, 
                       const Food& food, 
                       const Map& map, 
                       bool& is_game_over) const;

 private:
  // No private members needed for this implementation
};

#endif  // INCLUDE_RULES_H_