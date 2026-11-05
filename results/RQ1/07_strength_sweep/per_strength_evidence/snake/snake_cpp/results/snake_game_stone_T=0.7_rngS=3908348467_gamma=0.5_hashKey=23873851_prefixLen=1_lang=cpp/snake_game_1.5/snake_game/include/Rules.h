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
 * The Rules class manages the game logic including collision detection,
 * food consumption checks, and game state updates. It ensures that all
 * game rules are enforced consistently throughout the game lifecycle.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules object.
   * 
   * Initializes the rules engine with default settings.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * Evaluates whether the snake's current head position violates any game
   * boundary conditions or causes a self-collision.
   * 
   * @param snake The snake to check for collisions
   * @param map The game map to check against
   * @return bool True if a collision occurred, false otherwise
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines whether the snake's head position matches the food position.
   * 
   * @param snake The snake to check for food consumption
   * @param food The food to check against
   * @return bool True if food was consumed, false otherwise
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Applies game rules to update the state of the snake and food after each
   * game tick. This includes growing the snake when food is consumed and
   * generating new food.
   * 
   * @param snake The snake whose state needs updating
   * @param food The food whose state needs updating
   * @param map The game map (used for boundary checking)
   * @return bool True if the game should continue, false if game over
   */
  bool update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  static constexpr int kDefaultScoreIncrement = 10;  ///< Default points awarded per food consumed
  int score_;  ///< Current game score
};

#endif  // INCLUDE_RULES_H_