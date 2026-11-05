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

/**
 * @brief Implements game rules and state transitions
 * 
 * The Rules class contains all the business logic for the Snake game,
 * including collision detection, food consumption checks, and game state
 * updates. It acts as the decision maker for the game mechanics.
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
   * This method determines if the snake's head position is invalid,
   * either because it has hit the map boundaries or has collided with
   * its own body.
   * 
   * @param snake The snake entity to check
   * @param map The game map for boundary checking
   * @return true if collision occurred, false otherwise
   */
  bool checkCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines whether the snake's head position matches the food position,
   * indicating food consumption.
   * 
   * @param snake The snake entity
   * @param food The food item
   * @return true if food was consumed, false otherwise
   */
  bool checkFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method applies the results of collision and food consumption checks
   * to update the game state accordingly. It may trigger snake growth or
   * game over conditions.
   * 
   * @param snake The snake entity to update
   * @param food The food item to potentially consume
   * @param map The game map for boundary checking
   * @return true if game should continue, false if game over
   */
  bool updateGameState(Snake& snake, Food& food, const Map& map) const;

 private:
  /// @brief Flag indicating if the game is currently running
  bool is_running_;
};

#endif  // INCLUDE_RULES_H_