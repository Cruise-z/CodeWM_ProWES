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
 * The Rules class contains all the logic for determining game state,
 * handling collisions, and managing food consumption. It acts as the
 * rule engine that governs how the game behaves according to its core
 * mechanics.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rule engine with default settings.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * This method determines if the snake's head position is invalid due to
   * collision with its own body or the game map boundaries.
   * 
   * @param snake The snake to check for collisions
   * @param map The game map to check boundaries against
   * @return bool True if a collision occurred, false otherwise
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines whether the snake's head is currently occupying the same
   * position as the food.
   * 
   * @param snake The snake to check
   * @param food The food to check against
   * @return bool True if food has been consumed, false otherwise
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method applies the necessary state changes such as growing the
   * snake when food is consumed or ending the game if a collision occurs.
   * 
   * @param snake The snake whose state may change
   * @param food The food whose state may change
   * @param map The game map (passed for boundary checking)
   * @return bool True if the game should continue, false if game over
   */
  bool update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  static constexpr int kDefaultScoreIncrement = 10;  ///< Default points awarded per food consumed
  int score_;                                        ///< Current game score
};

#endif  // INCLUDE_RULES_H_