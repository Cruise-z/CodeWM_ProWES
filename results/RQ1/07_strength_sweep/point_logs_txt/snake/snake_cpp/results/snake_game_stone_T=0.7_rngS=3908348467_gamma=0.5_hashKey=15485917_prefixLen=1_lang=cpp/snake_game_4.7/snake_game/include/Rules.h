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
 * This class contains all the business logic for the game rules,
 * including collision detection, food consumption checks, and
 * game state management.
 */
class Rules {
 public:
  /// @brief A type alias for a 2D coordinate.
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Rules object.
   * 
   * Initializes the rules engine with default settings.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * @param snake The snake to check for collisions.
   * @param map The game map to check against.
   * @return bool True if a collision occurred, false otherwise.
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * @param snake The snake to check.
   * @param food The food to check against.
   * @return bool True if the snake's head position matches the food position, false otherwise.
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on the current conditions.
   * 
   * This method applies the rules to update the game state, such as
   * making the snake grow when food is consumed.
   * 
   * @param snake The snake whose state needs to be updated.
   * @param food The food whose state needs to be updated.
   * @param map The game map (used for boundary checks).
   * @return bool True if the game should continue, false if it should end.
   */
  bool UpdateGameState(Snake* snake, Food* food, const Map& map);

 private:
  /// @brief Flag indicating whether the game is currently running.
  bool is_running_;
};

#endif  // INCLUDE_RULES_H_