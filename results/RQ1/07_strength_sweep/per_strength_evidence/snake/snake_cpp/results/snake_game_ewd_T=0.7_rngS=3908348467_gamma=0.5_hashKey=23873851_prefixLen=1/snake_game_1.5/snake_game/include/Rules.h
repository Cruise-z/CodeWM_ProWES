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
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the logic for determining game state,
 * handling collisions, and managing the relationship between game entities.
 * It acts as the rule engine that governs how the game behaves according
 * to the defined gameplay mechanics.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rule engine with default settings. The rules engine
   * does not depend on specific game state but provides methods to evaluate
   * the current state against game rules.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * Determines whether the snake's head position is invalid due to:
   * - Collision with its own body
   * - Collision with the map boundaries
   * 
   * @param snake The snake to check for collisions
   * @param map The game map to check boundaries against
   * @return true if a collision occurred, false otherwise
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines whether the snake's head position matches the food's position,
   * indicating that the snake has eaten the food.
   * 
   * @param snake The snake to check for food consumption
   * @param food The food to check against
   * @return true if food was consumed, false otherwise
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method applies the game rules to transition the game from its
   * current state to the next state. It handles actions like:
   * - Making the snake grow when food is consumed
   * - Generating new food after consumption
   * - Ending the game if a collision occurs
   * 
   * @param snake The snake whose state may change
   * @param food The food whose state may change
   * @param map The game map (used for boundary checking)
   * @param game_over Reference to a boolean flag indicating game over state
   */
  void update_game_state(Snake& snake, Food& food, const Map& map, bool& game_over) const;

 private:
  static constexpr int kDefaultScoreIncrement = 10;  ///< Default points awarded per food consumed
};

#endif  // INCLUDE_RULES_H_