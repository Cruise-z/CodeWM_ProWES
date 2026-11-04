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
 * @brief Rules class encapsulates the game rules and state transitions.
 *
 * This class manages the game logic including collision detection,
 * food consumption checking, and overall game state updates.
 */
class Rules {
 public:
  /**
   * @brief Construct a new Rules object.
   *
   * Initializes the rules engine with default settings.
   */
  Rules();

  /**
   * @brief Check if the snake has collided with itself or the boundaries.
   *
   * @param snake The snake to check for collisions.
   * @param map The game map to check boundaries against.
   * @return true if there is a collision, false otherwise.
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Check if the snake has consumed the food.
   *
   * @param snake The snake to check.
   * @param food The food to check against.
   * @return true if the snake has consumed the food, false otherwise.
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Update the game state based on current conditions.
   *
   * This method handles the logic for updating the game state,
   * such as growing the snake when food is consumed.
   *
   * @param snake The snake whose state may change.
   * @param food The food whose state may change.
   * @param map The game map.
   */
  void UpdateGameState(Snake& snake, Food& food, const Map& map);

 private:
  /// Flag indicating whether the game is currently running
  bool is_running_;
};

#endif  // INCLUDE_RULES_H_