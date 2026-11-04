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
 * @brief Implements the game rules and state transitions for the Snake game.
 * 
 * The Rules class contains all the business logic for determining game state,
 * collision detection, and food consumption. It acts as the decision maker
 * for the game's progression.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules with default settings for game play.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * This method determines if the snake's head position is invalid, which
   * could be due to hitting the boundary or colliding with its own body.
   * 
   * @param snake The snake to check for collisions.
   * @param map The game map to check against.
   * @return bool True if a collision occurred, false otherwise.
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines if the snake's head is currently occupying the same position
   * as the food item.
   * 
   * @param snake The snake to check for food consumption.
   * @param food The food item to check against.
   * @return bool True if the snake has consumed the food, false otherwise.
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method applies the appropriate game state changes, such as making
   * the snake grow when food is consumed or ending the game if a collision occurs.
   * 
   * @param snake The snake whose state needs to be updated.
   * @param food The food item whose state needs to be updated.
   * @param map The game map used for validation.
   * @return bool True if the game should continue, false if it's over.
   */
  bool UpdateGameState(Snake* snake, Food* food, const Map& map);

 private:
  // Flag indicating whether the game is currently active
  bool is_game_active_;
};

#endif  // INCLUDE_RULES_H_