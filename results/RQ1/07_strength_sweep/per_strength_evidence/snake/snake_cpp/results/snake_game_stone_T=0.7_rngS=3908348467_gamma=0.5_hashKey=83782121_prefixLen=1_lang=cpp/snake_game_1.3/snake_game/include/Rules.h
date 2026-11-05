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
 * @brief Implements the game rules and state transitions for the Snake game.
 * 
 * The Rules class contains all the business logic for determining game state,
 * collision detection, food consumption, and other core game mechanics.
 * It operates on the state provided by the Snake, Food, and Map classes.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules engine with default settings. The rules engine
   * doesn't store state itself but uses the state of other components
   * to determine game outcomes.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with the game boundaries or itself.
   * 
   * Determines whether the snake's head position is outside the map boundaries
   * or has intersected with any part of its own body.
   * 
   * @param snake The current state of the snake
   * @param map The game map boundaries
   * @return true if a collision occurred, false otherwise
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines whether the snake's head position matches the food position.
   * 
   * @param snake The current state of the snake
   * @param food The current state of the food
   * @return true if food was consumed, false otherwise
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Applies the appropriate game state changes such as growing the snake
   * when food is consumed or ending the game when a collision occurs.
   * 
   * @param snake Reference to the snake whose state may be modified
   * @param food Reference to the food whose state may be modified
   * @param map The game map (used for boundary checks)
   * @return true if the game should continue, false if the game is over
   */
  bool UpdateGameState(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Flag indicating if the game is currently in a running state
  bool is_game_running_;
};

#endif  // INCLUDE_RULES_H_