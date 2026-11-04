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
 * The Rules class manages all game logic related to collision detection,
 * food consumption, and game state updates. It acts as the decision maker
 * for the game's progression and determines when the game should end.
 */
class Rules {
 public:
  /// @brief Type alias for game state
  enum class GameState {
    kPlaying,  ///< Game is currently in progress
    kGameOver  ///< Game has ended
  };

  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules with default settings and prepares for game start.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * Determines if the snake's head position is invalid due to collision.
   * 
   * @param snake The snake entity to check
   * @param map The game map to check against
   * @return bool True if a collision occurred, false otherwise
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines if the snake's head position matches the food position.
   * 
   * @param snake The snake entity to check
   * @param food The food item to check against
   * @return bool True if food was consumed, false otherwise
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method evaluates the current game state and transitions it if necessary.
   * It should be called after each game tick to determine if the game should continue.
   * 
   * @param snake The snake entity to evaluate
   * @param food The food item to evaluate
   * @param map The game map to evaluate against
   * @return GameState The updated game state
   */
  GameState UpdateGameState(const Snake& snake, const Food& food, const Map& map);

  /**
   * @brief Gets the current game state.
   * 
   * @return GameState The current state of the game
   */
  GameState GetGameState() const;

 private:
  /// @brief The current state of the game
  GameState game_state_;
  
  /// @brief Default game state (playing)
  static const GameState kDefaultGameState;
};

#endif  // INCLUDE_RULES_H_