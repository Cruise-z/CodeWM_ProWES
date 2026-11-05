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
 * The Rules class contains all the business logic for the Snake game,
 * including collision detection, food consumption checking, and game state
 * management. It acts as a pure rule engine that doesn't depend on UI or
 * environment-specific code.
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
   * with its own body or the map edges.
   * 
   * @param snake Reference to the snake object
   * @param map Reference to the game map
   * @return true if collision occurred, false otherwise
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines whether the snake's head position matches the food position.
   * 
   * @param snake Reference to the snake object
   * @param food Reference to the food object
   * @return true if food was consumed, false otherwise
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles the logic for growing the snake when food is eaten
   * and marking food as consumed. It should be called after checking for
   * food consumption.
   * 
   * @param snake Reference to the snake object to potentially grow
   * @param food Reference to the food object to consume
   */
  void UpdateGameState(Snake& snake, Food& food) const;

 private:
  /// @brief Flag indicating if the game is currently running
  bool is_running_;
};

#endif  // INCLUDE_RULES_H_