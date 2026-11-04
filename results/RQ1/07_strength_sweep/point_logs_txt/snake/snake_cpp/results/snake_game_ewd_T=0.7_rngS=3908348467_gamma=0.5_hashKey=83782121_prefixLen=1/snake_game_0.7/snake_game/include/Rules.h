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
#include "Map.h"

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the business logic for the Snake game.
 * It handles collision detection, food consumption checks, and game state updates.
 * This class is responsible for determining whether the game should continue or end
 * based on the current game state.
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
   * Determines if the snake's head position is invalid (out of bounds or collides
   * with its own body). This method should be called each frame to check for
   * game-over conditions.
   * 
   * @param snake Reference to the snake whose head position is checked
   * @param map Reference to the game map to validate positions
   * @return bool True if collision detected, false otherwise
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines if the snake's head is at the same position as the food.
   * This method should be called each frame to detect food consumption.
   * 
   * @param snake Reference to the snake whose head position is checked
   * @param food Reference to the food item to compare positions with
   * @return bool True if food is consumed, false otherwise
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles the transition between different game states.
   * It should be called after checking for collisions and food consumption
   * to update the game accordingly (e.g., grow the snake, generate new food,
   * or end the game).
   * 
   * @param snake Reference to the snake to potentially grow
   * @param food Reference to the food to potentially consume and regenerate
   * @param map Reference to the map (used for validation if needed)
   * @return bool True if game should continue, false if game over
   */
  bool UpdateGameState(Snake& snake, Food& food, const Map& map);

 private:
  // Flag to track if the game is currently running
  bool game_running_;
};

#endif  // INCLUDE_RULES_H_