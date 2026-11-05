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
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Defines the game rules and state transition logic.
 * 
 * The Rules class encapsulates all the business logic for determining
 * game state transitions, collision detection, and food consumption.
 * It operates on the current state of the snake, food, and map to enforce
 * game rules and update the game state accordingly.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules engine with default settings. This class
   * does not require any parameters as all game state is provided
   * through method calls.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with the map boundaries.
   * 
   * Determines whether the snake's head has moved outside the valid
   * playing area defined by the game map.
   * 
   * @param snake Reference to the snake object.
   * @param map Reference to the game map.
   * @return true if collision with boundaries occurred, false otherwise.
   */
  bool CheckBoundaryCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has collided with itself.
   * 
   * Determines whether the snake's head has intersected with any of its
   * body segments, indicating a self-collision.
   * 
   * @param snake Reference to the snake object.
   * @return true if self-collision detected, false otherwise.
   */
  bool CheckSelfCollision(const Snake& snake) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines whether the snake's head is currently positioned at the
   * same location as the food item.
   * 
   * @param snake Reference to the snake object.
   * @param food Reference to the food object.
   * @return true if food consumption occurred, false otherwise.
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Applies all relevant game rules to update the state of the game.
   * This includes handling food consumption, snake growth, and game over
   * conditions.
   * 
   * @param snake Reference to the snake object to update.
   * @param food Reference to the food object to update.
   * @param map Reference to the game map (used for boundary checks).
   * @return true if game should continue, false if game over condition met.
   */
  bool UpdateGameState(Snake& snake, Food& food, const Map& map);

 private:
  // Flag indicating if the game is over
  bool game_over_;
};

#endif  // INCLUDE_RULES_H_