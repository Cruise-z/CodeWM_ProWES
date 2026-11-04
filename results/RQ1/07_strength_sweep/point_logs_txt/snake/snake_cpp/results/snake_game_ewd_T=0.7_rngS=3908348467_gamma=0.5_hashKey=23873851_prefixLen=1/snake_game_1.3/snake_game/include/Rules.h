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
 * @brief Represents a point on the game grid.
 */
using Point = std::pair<int, int>;

/**
 * @brief Rules class encapsulates the game rules and state transitions.
 * 
 * This class handles all game logic related to collision detection,
 * food consumption, and overall game state management. It ensures
 * that the game follows the defined rules and transitions between states
 * appropriately.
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
   * @brief Destroy the Rules object.
   */
  ~Rules() = default;

  /**
   * @brief Check for collisions between the snake and game boundaries or itself.
   * 
   * This method determines if the snake has collided with the map boundaries
   * or with its own body, which should end the game.
   * 
   * @param snake The snake instance to check for collisions.
   * @param map The game map to check boundaries against.
   * @return true if a collision occurred, false otherwise.
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Check if the snake has consumed food.
   * 
   * This method verifies if the snake's head is at the same position as the food.
   * 
   * @param snake The snake instance to check.
   * @param food The food instance to compare positions with.
   * @return true if food has been consumed, false otherwise.
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Update the game state based on current conditions.
   * 
   * This method applies game rules to transition the game from one state to another.
   * For example, it may trigger snake growth when food is consumed or end the game
   * when a collision occurs.
   * 
   * @param snake The snake instance to update.
   * @param food The food instance to update.
   * @param map The game map for boundary checking.
   * @return true if the game should continue, false if the game has ended.
   */
  bool update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  // Flag indicating whether the game is currently running
  bool is_game_running_;
};

#endif  // INCLUDE_RULES_H_