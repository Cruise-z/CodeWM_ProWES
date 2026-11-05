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
 * checking collisions, and handling food consumption. It acts as the rule engine
 * that governs how the game behaves based on player actions and game events.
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
   * Determines whether the snake's head position is outside the map or
   * collides with any part of its own body.
   * 
   * @param snake The snake entity to check for collisions.
   * @param map The game map used for boundary checks.
   * @return true if a collision occurred, false otherwise.
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines whether the snake's head position matches the food position.
   * 
   * @param snake The snake entity to check for food consumption.
   * @param food The food item to check against.
   * @return true if food was consumed, false otherwise.
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles state transitions such as triggering snake growth
   * when food is consumed or ending the game when a collision occurs.
   * 
   * @param snake Reference to the snake whose state may change.
   * @param food Reference to the food that may be consumed.
   * @param map Reference to the game map for boundary checks.
   * @return true if the game should continue, false if the game is over.
   */
  bool update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  static constexpr int kDefaultScoreIncrement = 1;  ///< Default points added per food consumed
};

#endif  // INCLUDE_RULES_H_