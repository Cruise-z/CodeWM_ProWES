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
#include <vector>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the business logic for the Snake game,
 * including collision detection, food consumption handling, and game state
 * management. It acts as a pure rule engine that doesn't depend on
 * UI or environment-specific code.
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
   * This method determines if the game should end based on collision rules.
   * A collision occurs if the snake's head hits its own body or goes out
   * of the map boundaries.
   * 
   * @param snake The snake instance to check for collisions.
   * @param map The game map to check boundaries against.
   * @return true if a collision occurred, false otherwise.
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines whether the snake's head is currently at the same position
   * as the food.
   * 
   * @param snake The snake instance to check.
   * @param food The food instance to check against.
   * @return true if the snake has consumed the food, false otherwise.
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method applies all necessary state changes, such as making the
   * snake grow when food is consumed, or ending the game if a collision
   * occurs.
   * 
   * @param snake The snake instance to update.
   * @param food The food instance to update.
   * @param map The game map (used for boundary checks).
   * @param game_over Reference to the game over flag to update.
   */
  void UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const;

 private:
  // Default game parameters
  static constexpr int kDefaultWidth = 20;
  static constexpr int kDefaultHeight = 20;
};

#endif  // INCLUDE_RULES_H_