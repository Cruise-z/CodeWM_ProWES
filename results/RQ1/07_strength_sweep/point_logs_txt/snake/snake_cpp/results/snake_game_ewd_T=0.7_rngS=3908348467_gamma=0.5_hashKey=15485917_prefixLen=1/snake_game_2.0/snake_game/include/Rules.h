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
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining
 * game outcomes, checking collisions, and managing game state transitions.
 * It operates on the game components to enforce the rules of the Snake game.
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
   * @brief Checks if the snake has collided with itself.
   * 
   * Determines whether the snake's head has intersected with any part of its body.
   * 
   * @param snake The snake to check for self-collision
   * @return bool True if collision detected, false otherwise
   */
  bool checkSelfCollision(const Snake& snake) const;

  /**
   * @brief Checks if the snake has collided with the map boundaries.
   * 
   * Determines whether the snake's head has moved outside the valid map area.
   * 
   * @param snake The snake to check for boundary collision
   * @param map The map to check against
   * @return bool True if boundary collision detected, false otherwise
   */
  bool checkBoundaryCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines whether the snake's head is currently at the same position as the food.
   * 
   * @param snake The snake to check
   * @param food The food to check against
   * @return bool True if food consumption occurred, false otherwise
   */
  bool checkFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Applies all necessary rule updates such as snake growth when food is eaten
   * or game over conditions when collisions occur.
   * 
   * @param snake The snake whose state may change
   * @param food The food whose state may change
   * @param map The map for boundary checks
   * @param game_over Reference to game over flag to update
   * @return bool True if game should continue, false if game over
   */
  bool updateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const;

 private:
  // Rules configuration parameters
  static constexpr int kDefaultScoreIncrement = 10;
};

#endif  // INCLUDE_RULES_H_