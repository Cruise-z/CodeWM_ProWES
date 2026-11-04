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
#include <vector>

/**
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the logic for determining game state changes,
 * such as collision detection, food consumption, and game over conditions.
 * It operates on the current state of the game components to enforce rules.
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
   * This method determines if the snake's head position is either outside
   * the map boundaries or overlapping with any of its body segments.
   * 
   * @param snake The current state of the snake.
   * @param map The game map with boundaries.
   * @return true if a collision occurred, false otherwise.
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines whether the snake's head is at the same position as the food.
   * 
   * @param snake The current state of the snake.
   * @param food The current state of the food.
   * @return true if the snake has consumed the food, false otherwise.
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method applies all necessary state transitions, such as growing
   * the snake when food is consumed and regenerating food.
   * 
   * @param snake Reference to the snake whose state may change.
   * @param food Reference to the food whose state may change.
   * @param map The game map (read-only).
   * @return true if the game should continue, false if game over.
   */
  bool UpdateGameState(Snake& snake, Food& food, const Map& map) const;

 private:
  // No private members needed for current implementation
};

#endif  // INCLUDE_RULES_H_