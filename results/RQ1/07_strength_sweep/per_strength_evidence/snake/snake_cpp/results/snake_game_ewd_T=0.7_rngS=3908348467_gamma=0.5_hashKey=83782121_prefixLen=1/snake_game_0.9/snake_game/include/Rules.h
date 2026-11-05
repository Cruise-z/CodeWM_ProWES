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
 * collision detection, and food consumption. It evaluates whether the game
 * should continue or end based on the current state of the snake, food, and map.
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
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * Determines if the snake's head position is invalid, which could be due to
   * colliding with the map boundary or with the snake's own body.
   * 
   * @param snake Reference to the snake object
   * @param map Reference to the game map
   * @return true if collision detected, false otherwise
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines if the snake's head is at the same position as the food.
   * 
   * @param snake Reference to the snake object
   * @param food Reference to the food object
   * @return true if food is consumed, false otherwise
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Applies game rules to update the state, such as growing the snake when
   * food is consumed or ending the game when a collision occurs.
   * 
   * @param snake Reference to the snake object to potentially grow
   * @param food Reference to the food object to potentially consume
   * @param map Reference to the game map for validation
   * @param is_game_over Reference to boolean flag indicating game over state
   * @return true if game state was updated, false otherwise
   */
  bool UpdateGameState(Snake& snake, Food& food, const Map& map, bool& is_game_over) const;

 private:
  // No private members required for current implementation
};

#endif  // INCLUDE_RULES_H_