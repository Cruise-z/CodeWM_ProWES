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
 * @brief Implements the game rules and state transitions for the Snake game.
 * 
 * The Rules class contains all the logic for determining game state changes,
 * collision detection, and food consumption. It acts as the decision-making
 * component of the game, evaluating conditions and updating the game state
 * accordingly.
 */
class Rules {
 public:
  /// @brief A coordinate pair representing a position on the game grid.
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules engine with default settings for game logic.
   */
  Rules();

  /**
   * @brief Checks for collisions between the snake and game boundaries or itself.
   * 
   * Evaluates whether the snake has collided with the game map boundaries
   * or with its own body segments.
   * 
   * @param snake The snake entity to check for collisions.
   * @param map The game map that defines boundaries.
   * @return true if a collision occurred, false otherwise.
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines whether the snake's head position matches the food position.
   * 
   * @param snake The snake entity to check.
   * @param food The food item to check against.
   * @return true if the snake has consumed the food, false otherwise.
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Applies game rules to transition the game to its next state. This includes
   * handling food consumption, snake growth, and game over conditions.
   * 
   * @param snake The snake entity whose state needs updating.
   * @param food The food item that may be consumed.
   * @param map The game map for boundary checking.
   * @param game_over Reference to a boolean flag indicating game over state.
   * @return true if the game state was updated successfully, false otherwise.
   */
  bool UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const;

 private:
  /// @brief Flag indicating if the game is currently over.
  bool game_over_;
};

#endif  // INCLUDE_RULES_H_