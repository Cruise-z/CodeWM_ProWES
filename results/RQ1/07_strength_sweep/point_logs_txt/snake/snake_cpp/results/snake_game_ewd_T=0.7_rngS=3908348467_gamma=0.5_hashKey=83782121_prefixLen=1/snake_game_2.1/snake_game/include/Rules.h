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
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the business logic for the snake game,
 * including collision detection, food consumption checks, and game state
 * management. It acts as the central authority for determining valid
 * game actions and outcomes.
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
   * Determines whether the snake's head position intersects with any part
   * of its body or lies outside the map boundaries.
   * 
   * @param snake Reference to the snake entity
   * @param map Reference to the game map
   * @return true if a collision occurred
   * @return false if no collision occurred
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines whether the snake's head position matches the food position.
   * 
   * @param snake Reference to the snake entity
   * @param food Reference to the food entity
   * @return true if food was consumed
   * @return false if no food was consumed
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles the logic for advancing the game state,
   * such as growing the snake when food is consumed or ending
   * the game when a collision occurs.
   * 
   * @param snake Reference to the snake entity to potentially grow
   * @param food Reference to the food entity to potentially consume
   * @param map Reference to the game map for boundary checking
   * @return true if the game should continue
   * @return false if the game has ended
   */
  bool update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Flag indicating if the game is currently running
  bool is_game_running_;
};

#endif  // INCLUDE_RULES_H_