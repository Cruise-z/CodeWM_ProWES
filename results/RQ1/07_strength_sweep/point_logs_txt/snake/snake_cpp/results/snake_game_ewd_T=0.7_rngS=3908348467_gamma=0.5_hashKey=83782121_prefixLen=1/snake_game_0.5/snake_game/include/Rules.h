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
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the business logic for the Snake game,
 * including collision detection, food consumption checking, and game state
 * management. It acts as a pure rule engine that doesn't depend on
 * environment-specific concerns like I/O or rendering.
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
   * @brief Checks if the snake has collided with the boundaries or itself.
   * 
   * Determines if the snake's head position is outside the map boundaries
   * or if it has collided with its own body.
   * 
   * @param snake The snake to check for collisions
   * @param map The game map to check against
   * @return bool True if a collision occurred, false otherwise
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines if the snake's head position matches the food's position.
   * 
   * @param snake The snake to check
   * @param food The food to check against
   * @return bool True if food was consumed, false otherwise
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Applies game rules such as growing the snake when food is consumed
   * and generating new food when needed.
   * 
   * @param snake The snake whose state needs to be updated
   * @param food The food whose state needs to be updated
   * @param map The game map (used for boundary checks)
   */
  void UpdateGameState(Snake* snake, Food* food, const Map& map);

 private:
  // Flag to indicate if the game is currently running
  bool game_running_;
};

#endif  // INCLUDE_RULES_H_