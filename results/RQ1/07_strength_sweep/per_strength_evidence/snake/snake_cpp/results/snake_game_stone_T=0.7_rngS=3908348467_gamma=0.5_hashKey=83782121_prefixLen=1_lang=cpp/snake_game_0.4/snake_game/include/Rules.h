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

#include <vector>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the business logic for the game,
 * including collision detection, food consumption checks, and
 * game state management. It ensures that the game follows
 * established rules and transitions between states correctly.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules with default settings and references
   * to the game components.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * Determines whether the snake's head position is invalid due to
   * collision with its own body or the game map boundaries.
   * 
   * @param snake The snake to check for collisions.
   * @param map The game map to check against.
   * @return true if a collision occurred, false otherwise.
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines whether the snake's head position matches the food position.
   * 
   * @param snake The snake to check for food consumption.
   * @param food The food to check against.
   * @return true if food was consumed, false otherwise.
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method applies game rules to update the state, such as
   * growing the snake when food is consumed or ending the game
   * when a collision occurs.
   * 
   * @param snake The snake whose state needs updating.
   * @param food The food whose state needs updating.
   * @param map The game map for boundary checking.
   * @param game_over Reference to the game over flag to update.
   */
  void UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const;

 private:
  // Rules properties
  static constexpr int kScorePerFood = 10;  ///< Points awarded per food consumed
};

#endif  // INCLUDE_RULES_H_