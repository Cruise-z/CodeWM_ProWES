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
 * including collision detection, food consumption checks, and game state management.
 * It ensures that the game follows the defined rules and handles state transitions
 * appropriately.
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
   * @brief Checks for collisions between the snake and game boundaries or itself.
   * 
   * Determines if the snake has collided with the map boundaries or with its own body.
   * 
   * @param snake The snake to check for collisions.
   * @param map The game map to check boundaries against.
   * @return bool True if a collision occurred, false otherwise.
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines if the snake's head position matches the food position.
   * 
   * @param snake The snake to check for food consumption.
   * @param food The food to check against.
   * @return bool True if the snake has consumed the food, false otherwise.
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles the logic for updating game state such as:
   * - Growing the snake when food is consumed
   * - Ending the game when a collision occurs
   * 
   * @param snake The snake whose state needs to be updated.
   * @param food The food whose state needs to be updated.
   * @param map The game map used for boundary checking.
   * @param game_over Reference to a boolean flag indicating if the game is over.
   * @return bool True if the game state was successfully updated, false otherwise.
   */
  bool update_game_state(Snake& snake, Food& food, const Map& map, bool& game_over) const;

 private:
  /// @brief Flag indicating whether the game is currently over
  bool game_over_;
};

#endif  // INCLUDE_RULES_H_