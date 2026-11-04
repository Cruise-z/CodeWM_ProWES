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
 * @brief Governs game logic and state transitions.
 * 
 * The Rules class implements the core game rules including collision detection,
 * food consumption checks, and game state management. It ensures that the game
 * behaves according to the defined mechanics and maintains valid game states.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules with default settings and game parameters.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * This method determines whether the snake's head position is invalid,
   * either by colliding with its own body or going out of map bounds.
   * 
   * @param snake The snake object to check for collisions
   * @param map The game map to check against
   * @return true if collision occurred, false otherwise
   */
  bool checkCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines whether the snake's head position matches the food position,
   * indicating that the food has been consumed.
   * 
   * @param snake The snake object to check
   * @param food The food object to check against
   * @return true if food was consumed, false otherwise
   */
  bool checkFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles state transitions such as growing the snake when
   * food is consumed, or ending the game when a collision occurs.
   * 
   * @param snake The snake object to update
   * @param food The food object to update
   * @param map The game map to reference
   * @return true if game should continue, false if game over
   */
  bool updateGameState(Snake& snake, Food& food, const Map& map) const;

 private:
  /// @brief Flag indicating if the game is currently running
  bool is_running_;
};

#endif  // INCLUDE_RULES_H_