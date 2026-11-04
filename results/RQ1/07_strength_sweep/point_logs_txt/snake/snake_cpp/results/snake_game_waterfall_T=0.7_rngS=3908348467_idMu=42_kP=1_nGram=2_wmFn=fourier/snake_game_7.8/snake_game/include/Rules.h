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

/**
 * @brief Rules class encapsulates the game rules and state transitions.
 *
 * This class manages all the game rules including collision detection,
 * food consumption checks, and overall game state updates.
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
   * @brief Check for collisions between the snake and game boundaries or itself.
   *
   * @return true If a collision has occurred.
   * @return false If no collision has occurred.
   */
  bool CheckCollision() const;

  /**
   * @brief Check if the snake has consumed food.
   *
   * @return true If food has been consumed.
   * @return false If no food has been consumed.
   */
  bool CheckFoodConsumption() const;

  /**
   * @brief Update the game state based on current conditions.
   *
   * This method should be called regularly to update game state,
   * such as handling food consumption and triggering snake growth.
   */
  void UpdateGameState();

 private:
  /// Reference to the snake in the game
  const Snake& snake_;
  
  /// Reference to the food in the game
  const Food& food_;
  
  /// Reference to the game map
  const Map& map_;

  /// Flag indicating if the game is over
  bool is_game_over_;
};

#endif  // INCLUDE_RULES_H_