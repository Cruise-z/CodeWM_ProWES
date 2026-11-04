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
 * @brief Manages game rules and state transitions.
 * 
 * This class encapsulates all the business logic for the game,
 * including collision detection, food consumption checks, and
 * game state updates. It acts as the rules engine that governs
 * how the game evolves over time.
 */
class Rules {
 public:
  /// @brief A coordinate pair representing a position on the game grid.
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules engine with default parameters.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * @param snake The snake object to check for collisions.
   * @param map The map object to check against boundaries.
   * @return true if a collision occurred, false otherwise.
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * @param snake The snake object to check for food consumption.
   * @param food The food object to check against.
   * @return true if the snake's head position matches the food position, false otherwise.
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method orchestrates the application of game rules, including:
   * - Handling food consumption (growing the snake)
   * - Generating new food when consumed
   * - Checking for game-over conditions
   * 
   * @param snake The snake object to update.
   * @param food The food object to update.
   * @param map The map object to validate against.
   * @return true if the game should continue, false if game-over condition is met.
   */
  bool UpdateGameState(Snake* snake, Food* food, const Map& map);

 private:
  /// @brief Flag indicating if the game is currently running.
  bool is_running_;
};

#endif  // INCLUDE_RULES_H_