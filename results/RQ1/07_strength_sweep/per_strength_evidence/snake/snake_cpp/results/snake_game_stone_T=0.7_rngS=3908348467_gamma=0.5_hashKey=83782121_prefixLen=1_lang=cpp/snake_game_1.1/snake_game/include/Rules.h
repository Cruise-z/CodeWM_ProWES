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
 * The Rules class contains all the business logic for the snake game,
 * including collision detection, food consumption checks, and game state updates.
 * It operates on the game components to enforce the rules of play.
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
   * @brief Checks for collisions between the snake and game boundaries or itself.
   * 
   * Determines if the snake's head has collided with the map boundaries
   * or with any of its own body segments.
   * 
   * @param snake The snake entity to check for collisions
   * @param map The game map to check against
   * @return bool True if a collision occurred, false otherwise
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines if the snake's head position matches the food position.
   * 
   * @param snake The snake entity to check
   * @param food The food item to check against
   * @return bool True if food was consumed, false otherwise
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles state transitions such as growing the snake
   * when food is consumed, or ending the game when a collision occurs.
   * 
   * @param snake The snake entity to update
   * @param food The food item to update
   * @param map The game map (used for boundary checks)
   * @return bool True if the game should continue, false if game over
   */
  bool UpdateGameState(Snake* snake, Food* food, const Map& map);

 private:
  /// @brief Flag indicating if the game is currently running
  bool is_game_running_;
  
  /// @brief Default value for game running state
  static const bool kDefaultGameRunningState;
};

#endif  // INCLUDE_RULES_H_