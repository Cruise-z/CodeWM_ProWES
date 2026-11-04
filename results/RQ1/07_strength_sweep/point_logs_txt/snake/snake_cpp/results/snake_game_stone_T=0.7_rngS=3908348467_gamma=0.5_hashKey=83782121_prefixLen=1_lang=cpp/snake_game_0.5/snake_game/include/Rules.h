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

#include <vector>
#include "Snake.h"
#include "Food.h"

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class manages all game logic including collision detection,
 * food consumption checks, and game state updates. It ensures the game
 * follows defined rules and transitions between states appropriately.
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
   * @brief Checks if the snake has collided with itself or boundaries.
   * 
   * Determines whether the snake's head position violates game boundaries
   * or collides with its own body segments.
   * 
   * @param snake The snake to check for collisions.
   * @param map The game map to check boundaries against.
   * @return true if a collision occurred, false otherwise.
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines whether the snake's head position matches the food position.
   * 
   * @param snake The snake to check for food consumption.
   * @param food The food to check against.
   * @return true if food was consumed, false otherwise.
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Applies game rules to update the state, such as growing the snake
   * when food is consumed or ending the game when collisions occur.
   * 
   * @param snake The snake whose state needs updating.
   * @param food The food whose state needs updating.
   * @param map The game map to check boundaries against.
   * @param game_over Reference to boolean flag indicating game over state.
   * @return true if game state was updated successfully, false otherwise.
   */
  bool UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const;

 private:
  // Rule properties
  static constexpr int kScorePerFood = 10;  ///< Points awarded per food consumed
};

#endif  // INCLUDE_RULES_H_