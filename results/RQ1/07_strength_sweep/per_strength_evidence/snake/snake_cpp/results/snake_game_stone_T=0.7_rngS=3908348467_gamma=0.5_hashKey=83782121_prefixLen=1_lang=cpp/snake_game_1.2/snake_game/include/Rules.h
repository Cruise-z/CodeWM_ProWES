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
 * collision detection, and food consumption. It acts as the decision maker
 * for the game's progression.
 */
class Rules {
 public:
  /// @brief Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules engine with references to game components.
   * 
   * @param snake Reference to the game's snake
   * @param food Reference to the game's food
   * @param map Reference to the game's map
   */
  Rules(const Snake& snake, const Food& food, const Map& map);

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * Determines if the snake's head position is invalid due to collision
   * with its own body or the game boundaries.
   * 
   * @return true if a collision occurred, false otherwise
   */
  bool CheckCollision() const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines if the snake's head position matches the food position.
   * 
   * @return true if food was consumed, false otherwise
   */
  bool CheckFoodConsumption() const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method applies the rules to update the game state, such as
   * growing the snake when food is consumed or ending the game on collision.
   */
  void UpdateGameState();

 private:
  /// @brief Reference to the game's snake component
  const Snake& snake_;

  /// @brief Reference to the game's food component
  const Food& food_;

  /// @brief Reference to the game's map component
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_