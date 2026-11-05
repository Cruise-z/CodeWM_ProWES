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
 * The Rules class manages all game logic including collision detection,
 * food consumption handling, and game state updates. It acts as the
 * decision-making layer between game components.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules engine with references to game components
   * needed for rule enforcement.
   * 
   * @param snake Reference to the snake entity
   * @param food Reference to the food item
   * @param map Reference to the game map
   */
  Rules(const Snake& snake, const Food& food, const Map& map);

  /**
   * @brief Checks if the snake has collided with itself or boundaries.
   * 
   * Evaluates the current snake position against game boundaries and
   * self-collision conditions to determine if the game should end.
   * 
   * @return true if collision detected, false otherwise
   */
  bool CheckCollision() const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines if the snake's head position matches the food position,
   * indicating food consumption.
   * 
   * @return true if food consumed, false otherwise
   */
  bool CheckFoodConsumption() const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Applies game rules to modify game state such as growing the snake
   * when food is consumed or ending the game when collisions occur.
   * 
   * @return true if game should continue, false if game over
   */
  bool UpdateGameState();

 private:
  /// Reference to the snake entity for collision and position checks
  const Snake& snake_;
  
  /// Reference to the food item for consumption checks
  const Food& food_;
  
  /// Reference to the game map for boundary checks
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_