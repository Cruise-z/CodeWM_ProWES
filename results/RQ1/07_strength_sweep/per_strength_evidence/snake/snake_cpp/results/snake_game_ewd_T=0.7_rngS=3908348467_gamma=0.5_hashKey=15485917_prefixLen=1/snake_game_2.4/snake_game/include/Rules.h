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
#include "Map.h"

/**
 * @brief Governs the rules and state transitions of the Snake game.
 * 
 * The Rules class encapsulates all game logic related to collision detection,
 * food consumption, and overall game state management. It ensures that the
 * game follows consistent rules and handles state transitions appropriately.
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
   * @brief Checks if the snake has collided with itself.
   * 
   * Determines whether the snake's head has collided with any of its body segments.
   * 
   * @param snake The snake to check for collisions.
   * @param map The game map to consider for boundary checks.
   * @return True if a collision occurred, false otherwise.
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines whether the snake's head is at the same position as the food.
   * 
   * @param snake The snake to check.
   * @param food The food item to check against.
   * @return True if food was consumed, false otherwise.
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method orchestrates the application of game rules, including
   * handling food consumption, snake growth, and detecting game-over conditions.
   * 
   * @param snake The snake whose state needs to be updated.
   * @param food The food item whose state needs to be updated.
   * @param map The game map to consider for boundary checks.
   * @return True if the game should continue, false if the game is over.
   */
  bool update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Flag indicating whether the game is currently running.
  bool is_game_running_;
};

#endif  // INCLUDE_RULES_H_