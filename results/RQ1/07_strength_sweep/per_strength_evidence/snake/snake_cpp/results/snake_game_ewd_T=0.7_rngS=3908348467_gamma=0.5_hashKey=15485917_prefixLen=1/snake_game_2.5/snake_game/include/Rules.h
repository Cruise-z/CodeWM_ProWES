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
#include "Map.h"

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining game state
 * transitions, collision detection, and food consumption. It operates on the
 * game entities provided by the other components.
 */
class Rules {
 public:
  /**
   * @brief Checks if the snake has collided with the map boundaries or itself.
   * 
   * This method determines whether the snake's head position is outside the
   * map boundaries or if it has collided with its own body.
   * 
   * @param snake The snake to check for collisions
   * @param map The game map to check against
   * @return true if a collision occurred, false otherwise
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * This method determines whether the snake's head is at the same position
   * as the food, indicating food consumption.
   * 
   * @param snake The snake that might consume food
   * @param food The food to check for consumption
   * @return true if the food was consumed, false otherwise
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method performs necessary state updates such as growing the snake
   * when food is consumed, and handling game over conditions when collisions occur.
   * 
   * @param snake The snake whose state needs updating
   * @param food The food whose state needs updating
   * @param map The map for boundary checks
   * @param game_over Reference to a boolean indicating if the game is over
   * @return true if the game should continue, false if it should end
   */
  bool update_game_state(Snake& snake, Food& food, const Map& map, bool& game_over) const;

 private:
  /// @brief Helper method to check if two positions are equal
  bool positions_equal(const std::pair<int, int>& pos1, const std::pair<int, int>& pos2) const;
};

#endif  // INCLUDE_RULES_H_