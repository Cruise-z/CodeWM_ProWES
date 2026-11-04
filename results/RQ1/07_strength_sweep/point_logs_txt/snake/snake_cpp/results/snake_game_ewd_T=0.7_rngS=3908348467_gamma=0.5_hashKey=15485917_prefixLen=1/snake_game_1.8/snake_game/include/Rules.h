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
 * It evaluates whether the snake has collided with itself or the boundaries,
 * whether it has consumed food, and updates the game state accordingly.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * @param map The game map that defines the boundaries and constraints
   */
  explicit Rules(const Map& map);

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * This method determines if the snake's head position is invalid due to
   * collision with its own body or the map boundaries.
   * 
   * @param snake The snake whose position is to be checked
   * @return true if a collision occurred, false otherwise
   */
  bool checkCollision(const Snake& snake) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * This method determines if the snake's head position matches the food's
   * position, indicating that food has been consumed.
   * 
   * @param snake The snake whose position is to be checked
   * @param food The food item to check against
   * @return true if food has been consumed, false otherwise
   */
  bool checkFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method applies the rules to update the game state, such as
   * making the snake grow when food is consumed.
   * 
   * @param snake The snake whose state needs to be updated
   * @param food The food item whose state may change
   */
  void updateGameState(Snake& snake, Food& food) const;

 private:
  // Reference to the game map to enforce boundaries
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_