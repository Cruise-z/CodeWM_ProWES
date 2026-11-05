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
 * @brief Implements the game rules and state transitions for the snake game.
 * 
 * The Rules class contains all the business logic for determining game state,
 * checking collisions, handling food consumption, and updating the game accordingly.
 * It acts as the decision engine for the game.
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
   * Evaluates the current snake position against game boundaries and its own body
   * to determine if a collision has occurred.
   * 
   * @param snake The snake entity to check for collisions
   * @param map The game map to check boundaries against
   * @return bool True if a collision occurred, false otherwise
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines whether the snake's head position matches the food position.
   * 
   * @param snake The snake entity to check
   * @param food The food item to check against
   * @return bool True if food was consumed, false otherwise
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Applies the appropriate game state changes such as growing the snake
   * when food is consumed or ending the game when a collision occurs.
   * 
   * @param snake The snake entity to potentially grow
   * @param food The food item to potentially consume
   * @param map The game map for boundary checking
   * @return bool True if the game should continue, false if game over
   */
  bool update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  static constexpr int kDefaultScoreIncrement = 10;
  int score_;
};

#endif  // INCLUDE_RULES_H_