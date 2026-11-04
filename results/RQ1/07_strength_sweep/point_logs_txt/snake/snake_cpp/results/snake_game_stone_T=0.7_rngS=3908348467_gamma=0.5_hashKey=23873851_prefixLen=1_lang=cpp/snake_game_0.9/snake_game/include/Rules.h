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
 * The Rules class contains all the business logic for determining game state,
 * checking collisions, and managing the relationship between game entities.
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
   * @param snake The snake to check for collisions
   * @param map The game map to check against
   * @return bool True if a collision occurred, false otherwise
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * @param snake The snake to check
   * @param food The food to check
   * @return bool True if the snake's head is at the same position as the food, false otherwise
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles state transitions such as growing the snake when food is eaten
   * and checking for game over conditions.
   * 
   * @param snake The snake whose state needs to be updated
   * @param food The food whose state needs to be updated
   * @param map The game map (used for boundary checks)
   * @return bool True if the game should continue, false if game over
   */
  bool UpdateGameState(Snake& snake, Food& food, const Map& map);

 private:
  /// Flag indicating if the game is currently running
  bool is_game_running_;
};

#endif  // INCLUDE_RULES_H_