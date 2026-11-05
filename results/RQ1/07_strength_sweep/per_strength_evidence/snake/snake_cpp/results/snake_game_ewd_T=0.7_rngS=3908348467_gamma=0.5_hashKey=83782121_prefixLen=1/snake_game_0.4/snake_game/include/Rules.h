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
 * @brief Implements game rules and state transitions for the Snake game.
 * 
 * The Rules class contains all the business logic for determining game state,
 * checking for collisions, and managing the interaction between game entities.
 * It encapsulates the core game mechanics that define how the game behaves.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules engine with references to the game components
   * it needs to enforce game rules and check state transitions.
   * 
   * @param snake Reference to the game's snake entity
   * @param food Reference to the game's food entity
   * @param map Reference to the game's map entity
   */
  Rules(const Snake& snake, const Food& food, const Map& map);

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * Evaluates whether the snake's head position is invalid due to collision
   * with its own body or the edges of the game map.
   * 
   * @return true If a collision has occurred
   * @return false If no collision has occurred
   */
  bool CheckCollision() const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines whether the snake's head is currently positioned at the same
   * location as the food item.
   * 
   * @return true If food has been consumed
   * @return false If no food consumption has occurred
   */
  bool CheckFoodConsumption() const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Applies the appropriate state changes such as making the snake grow
   * when food is consumed, or ending the game when a collision occurs.
   * 
   * @param game_over Reference to a boolean flag indicating game over state
   */
  void UpdateGameState(bool& game_over) const;

 private:
  // References to game components needed for rule enforcement
  const Snake& snake_;
  const Food& food_;
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_