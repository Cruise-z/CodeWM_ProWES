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
#include "Map.h"

/**
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining
 * game state changes, such as collision detection, food consumption,
 * and game over conditions. It operates on the game state provided
 * by other components.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules with a reference to the game map.
   * 
   * @param map The game map used for boundary checks and positioning.
   */
  explicit Rules(const Map& map);

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * This method determines if the snake's head position is invalid,
   * either because it's outside the map boundaries or because it
   * intersects with its own body.
   * 
   * @param snake_head The current position of the snake's head.
   * @param snake_body The current body positions of the snake.
   * @return bool True if a collision occurred, false otherwise.
   */
  bool checkCollision(const std::pair<int, int>& snake_head,
                      const std::vector<std::pair<int, int>>& snake_body) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines if the snake's head position matches the food position.
   * 
   * @param snake_head The current position of the snake's head.
   * @param food_position The current position of the food.
   * @return bool True if food was consumed, false otherwise.
   */
  bool checkFoodConsumption(const std::pair<int, int>& snake_head,
                            const std::pair<int, int>& food_position) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method encapsulates the logic for updating game state
   * such as checking for collisions, food consumption, and
   * determining if the game should continue.
   * 
   * @param snake_head The current position of the snake's head.
   * @param snake_body The current body positions of the snake.
   * @param food_position The current position of the food.
   * @param is_game_over Reference to a boolean indicating game over state.
   * @param should_grow Reference to a boolean indicating if snake should grow.
   * @return bool True if the game state was updated successfully, false otherwise.
   */
  bool updateGameState(const std::pair<int, int>& snake_head,
                       const std::vector<std::pair<int, int>>& snake_body,
                       const std::pair<int, int>& food_position,
                       bool* is_game_over,
                       bool* should_grow) const;

 private:
  // Reference to the game map for boundary checks
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_