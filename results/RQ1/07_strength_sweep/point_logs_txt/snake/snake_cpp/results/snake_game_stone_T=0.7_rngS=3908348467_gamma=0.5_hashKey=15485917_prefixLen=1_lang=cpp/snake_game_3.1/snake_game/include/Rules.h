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
 * @brief Implements game rules and state transitions.
 * 
 * This class contains all the business logic for the game rules,
 * including collision detection, food consumption checks, and
 * game state management.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules with default settings.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * @param snake The snake to check for collisions.
   * @param map The game map to check against.
   * @return True if a collision occurred, false otherwise.
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * @param snake The snake to check.
   * @param food The food to check against.
   * @return True if the snake's head is at the same position as the food, false otherwise.
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles the logic for updating the game after each move,
   * including checking for collisions, food consumption, and other state
   * transitions.
   * 
   * @param snake The snake whose state needs to be updated.
   * @param food The food whose state needs to be updated.
   * @param map The game map to check against.
   * @return True if the game should continue, false if the game is over.
   */
  bool UpdateGameState(Snake* snake, Food* food, const Map& map);

 private:
  // Flag indicating if the game is currently running
  bool is_running_;
};

#endif  // INCLUDE_RULES_H_