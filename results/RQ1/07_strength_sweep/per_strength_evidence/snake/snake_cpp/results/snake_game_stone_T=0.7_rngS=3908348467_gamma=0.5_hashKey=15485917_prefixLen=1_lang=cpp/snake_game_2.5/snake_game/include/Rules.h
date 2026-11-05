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

#include <vector>
#include <cstdint>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining
 * game state changes, collision detection, and food consumption.
 * It operates on the current state of the snake, food, and map
 * to enforce game rules.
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
   * This method determines if the snake's head position is invalid,
   * either because it has hit the boundary of the map or collided
   * with its own body.
   * 
   * @param snake The snake object to check for collisions.
   * @param map The map object to check against boundaries.
   * @return bool True if a collision occurred, false otherwise.
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines if the snake's head position matches the food's position.
   * 
   * @param snake The snake object to check.
   * @param food The food object to check against.
   * @return bool True if the snake has consumed the food, false otherwise.
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method applies the rules to transition the game to its next state.
   * It handles food consumption, snake growth, and game over conditions.
   * 
   * @param snake The snake object to update.
   * @param food The food object to update.
   * @param map The map object to check boundaries.
   * @return bool True if the game should continue, false if game over.
   */
  bool update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  // Flag indicating whether the game is over
  bool game_over_;
};

#endif  // INCLUDE_RULES_H_