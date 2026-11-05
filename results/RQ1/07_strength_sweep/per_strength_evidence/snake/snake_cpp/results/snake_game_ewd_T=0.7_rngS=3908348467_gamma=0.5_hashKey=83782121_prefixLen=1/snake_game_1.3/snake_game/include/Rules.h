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
#include <utility>

/**
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the business logic for the Snake game,
 * including collision detection, food consumption checks, and game state
 * management. It acts as a pure rule engine that doesn't depend on
 * UI or I/O operations.
 */
class Rules {
 public:
  /// @brief Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules engine with default settings.
   */
  Rules();

  /**
   * @brief Checks for collisions between the snake and game boundaries or itself.
   * 
   * Determines if the snake has collided with the map boundaries or with
   * its own body, which would result in game over.
   * 
   * @param snake Reference to the snake object to check
   * @param map Reference to the game map to check boundaries
   * @return true if a collision occurred, false otherwise
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines if the snake's head position matches the food position,
   * indicating that food has been consumed.
   * 
   * @param snake Reference to the snake object
   * @param food Reference to the food object
   * @return true if food was consumed, false otherwise
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Applies game rules to update the state, such as growing the snake
   * when food is consumed, or ending the game when a collision occurs.
   * 
   * @param snake Reference to the snake object to potentially grow
   * @param food Reference to the food object to possibly consume
   * @param map Reference to the game map for boundary checks
   * @return true if the game should continue, false if game over
   */
  bool UpdateGameState(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Flag indicating whether the game is currently running
  bool game_running_;
};

#endif  // INCLUDE_RULES_H_