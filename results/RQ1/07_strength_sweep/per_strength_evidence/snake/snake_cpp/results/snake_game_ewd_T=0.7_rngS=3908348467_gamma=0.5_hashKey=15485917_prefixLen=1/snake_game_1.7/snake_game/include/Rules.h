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
#include "Map.h"
#include "Snake.h"
#include "Food.h"

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the business logic for the snake game,
 * including collision detection, food consumption checks, and game state
 * management. It operates on the game components to enforce the rules
 * and determine the next game state.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * @param map Reference to the game map used for boundary checks
   */
  explicit Rules(const Map& map);

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * This method determines if the snake's head position is invalid due to
   * collision with its own body or the map edges.
   * 
   * @param snake Reference to the snake object to check
   * @return true if a collision occurred, false otherwise
   */
  bool checkCollision(const Snake& snake) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines if the snake's head position matches the food position.
   * 
   * @param snake Reference to the snake object
   * @param food Reference to the food object
   * @return true if food was consumed, false otherwise
   */
  bool checkFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method applies the rules to transition the game to the next state.
   * It handles snake growth when food is consumed and checks for game-over
   * conditions.
   * 
   * @param snake Reference to the snake object to update
   * @param food Reference to the food object to update
   * @return true if the game should continue, false if game over
   */
  bool updateGameState(Snake& snake, Food& food);

 private:
  // Reference to the game map for boundary checks
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_