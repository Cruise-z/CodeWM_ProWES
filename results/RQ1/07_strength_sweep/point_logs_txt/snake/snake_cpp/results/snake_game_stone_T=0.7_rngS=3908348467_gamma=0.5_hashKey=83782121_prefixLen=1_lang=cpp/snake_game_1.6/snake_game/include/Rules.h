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
 * @brief Implements the game rules and state transitions for the Snake game.
 * 
 * The Rules class contains all the business logic for determining game state,
 * checking collisions, and handling food consumption. It acts as the decision
 * maker for the game flow.
 */
class Rules {
 public:
  /// @brief Type alias for game state
  enum class GameState {
    kPlaying,  ///< Game is actively running
    kGameOver, ///< Game has ended due to collision or other conditions
    kWin       ///< Player has won (optional win condition)
  };

  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules engine with default settings.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or boundaries.
   * 
   * Determines if the snake's head position is invalid (hitting walls or itself).
   * 
   * @param snake The snake entity to check
   * @param map The game map for boundary checking
   * @return true if collision occurred, false otherwise
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines if the snake's head position matches the food position.
   * 
   * @param snake The snake entity to check
   * @param food The food item to check against
   * @return true if food was consumed, false otherwise
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Evaluates the current game state and transitions to appropriate states
   * (e.g., from playing to game over).
   * 
   * @param snake The snake entity to evaluate
   * @param food The food item to evaluate
   * @param map The game map to evaluate
   * @return GameState The updated game state
   */
  GameState UpdateGameState(const Snake& snake, const Food& food, const Map& map) const;

  /**
   * @brief Gets the current game state.
   * 
   * @return GameState The current state of the game
   */
  GameState GetGameState() const;

 private:
  /// @brief The current state of the game
  GameState game_state_;
};

#endif  // INCLUDE_RULES_H_