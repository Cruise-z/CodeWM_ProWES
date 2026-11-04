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
 * @brief Implements the game rules and state transitions for the Snake game.
 * 
 * The Rules class contains all the logic for determining game state changes,
 * collision detection, and food consumption events.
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
   * @param snake The snake to check for collisions
   * @param map The game map to check against
   * @return true if a collision occurred, false otherwise
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * @param snake The snake to check
   * @param food The food to check against
   * @return true if the snake's head position matches the food position, false otherwise
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles the transition from one game state to another,
   * such as growing the snake when food is consumed or ending the game
   * when a collision occurs.
   * 
   * @param snake The snake whose state may change
   * @param food The food whose state may change
   * @param map The game map
   * @return true if the game should continue, false if the game has ended
   */
  bool update_game_state(Snake& snake, Food& food, const Map& map) const;

 private:
  /** @brief Flag indicating if the game is currently running */
  bool game_running_;
};

#endif  // INCLUDE_RULES_H_