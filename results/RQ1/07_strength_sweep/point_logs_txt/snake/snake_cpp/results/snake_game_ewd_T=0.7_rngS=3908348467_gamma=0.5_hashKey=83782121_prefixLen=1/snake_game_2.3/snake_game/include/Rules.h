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
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the business logic for the snake game,
 * including collision detection, food consumption handling, and game state
 * management. It evaluates the relationships between game entities and
 * determines appropriate responses to game events.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules engine with default settings for game logic.
   */
  Rules();

  /**
   * @brief Checks for collisions between the snake and game boundaries or itself.
   * 
   * Determines whether the snake's head position collides with the map boundaries
   * or with any segment of the snake's own body.
   * 
   * @param snake Reference to the snake entity to check
   * @param map Reference to the game map to check boundaries
   * @return true if a collision occurred
   * @return false if no collision occurred
   */
  bool check_collision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines whether the snake's head position matches the food position.
   * 
   * @param snake Reference to the snake entity
   * @param food Reference to the food entity
   * @return true if snake head is at food position
   * @return false if snake head is not at food position
   */
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Applies the consequences of food consumption (snake growth) and
   * collision events (game over). This method modifies the state of
   * the snake and food entities as needed.
   * 
   * @param snake Reference to the snake entity to potentially grow
   * @param food Reference to the food entity to potentially consume
   * @param map Reference to the game map for generating new food
   */
  void update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Flag indicating if the game is currently in a game-over state
  bool is_game_over_;
};

#endif  // INCLUDE_RULES_H_