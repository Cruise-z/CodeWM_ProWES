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
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class manages the core game logic including collision detection,
 * food consumption checks, and game state updates. It ensures that the game
 * follows defined rules and transitions between valid states.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules object.
   * 
   * Initializes the rules with default settings for game logic.
   */
  Rules();

  /**
   * @brief Checks for collisions between snake and game boundaries or itself.
   * 
   * Determines if the snake has collided with the game map boundaries
   * or with its own body segments.
   * 
   * @param snake The snake entity to check for collisions
   * @param map The game map containing boundaries
   * @return bool True if a collision occurred, false otherwise
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines if the snake's head position matches the food position.
   * 
   * @param snake The snake entity to check
   * @param food The food entity to check against
   * @return bool True if food has been consumed, false otherwise
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Applies game rules to update the state, such as making the snake grow
   * when food is consumed or ending the game if a collision occurs.
   * 
   * @param snake The snake entity to update
   * @param food The food entity to update
   * @param map The game map (used for boundary checking)
   * @param food_consumed Flag indicating if food was consumed in this tick
   * @param collision_occurred Flag indicating if a collision occurred
   * @return bool True if the game should continue, false if game over
   */
  bool update_game_state(Snake& snake, Food& food, const Map& map,
                         bool food_consumed, bool collision_occurred) const;

 private:
  static constexpr int kDefaultScoreIncrement = 10;  ///< Default points awarded per food eaten
  int score_;  ///< Current game score
};

#endif  // INCLUDE_RULES_H_