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
#include "Map.h"
#include <utility>

/**
 * @brief Implements game rules and state transitions for the snake game.
 * 
 * The Rules class contains all the logic for determining game state changes,
 * such as collision detection, food consumption, and game over conditions.
 * It operates on the game entities provided by the Game class.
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
   * Determines whether the snake's head position is invalid due to collision
   * with its own body or the game map boundaries.
   * 
   * @param snake The snake entity to check for collisions.
   * @param map The game map to check against.
   * @return true if a collision occurred, false otherwise.
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines whether the snake's head position matches the food position.
   * 
   * @param snake The snake entity to check.
   * @param food The food item to check against.
   * @return true if the snake has consumed the food, false otherwise.
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles state transitions such as growing the snake when
   * food is consumed, or ending the game when a collision occurs.
   * 
   * @param snake The snake entity to update.
   * @param food The food item to update.
   * @param map The game map to check.
   * @return true if the game should continue, false if the game is over.
   */
  bool UpdateGameState(Snake& snake, Food& food, const Map& map) const;

 private:
  /// Flag indicating if the game is currently in a game-over state
  bool game_over_;
};

#endif  // INCLUDE_RULES_H_