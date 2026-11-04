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

#include <utility>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the business logic for the snake game,
 * including collision detection, food consumption checks, and game state
 * management. It ensures that the game follows the defined rules and
 * transitions between states appropriately.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules engine with default settings and configurations.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * This method determines whether the snake's head position is invalid,
   * either because it has hit the map boundaries or has collided with
   * its own body.
   * 
   * @param snake The snake entity to check for collisions
   * @param map The game map to check against boundaries
   * @return true if a collision occurred, false otherwise
   */
  bool checkCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines whether the snake's head is at the same position as the food,
   * indicating that the food has been consumed.
   * 
   * @param snake The snake entity to check
   * @param food The food item to check against
   * @return true if the food was consumed, false otherwise
   */
  bool checkFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles the logic for updating the game state after each
   * game tick. It checks for collisions, food consumption, and triggers
   * appropriate actions such as growing the snake or ending the game.
   * 
   * @param snake The snake entity to update
   * @param food The food item to update
   * @param map The game map to check against
   * @return true if the game should continue, false if the game is over
   */
  bool updateGameState(Snake& snake, Food& food, const Map& map) const;

 private:
  /// @brief Default value for game over condition
  static constexpr bool GAME_OVER = false;
  
  /// @brief Default value for game continuing
  static constexpr bool CONTINUE_GAME = true;
};

#endif  // INCLUDE_RULES_H_