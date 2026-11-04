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
#include "Map.h"
#include <cstdint>

// Forward declaration
class Snake;
class Map;

/**
 * @brief Game rules and state transition manager
 * 
 * This class encapsulates all game rules and state transition logic.
 * It handles collision detection, food consumption checks, and game state updates.
 * The rules are applied in a specific order during each game tick to determine
 * the next game state.
 */
class Rules {
 public:
  /**
   * @brief Check if the snake has collided with boundaries or itself
   * 
   * Determines whether the snake's head position is outside the map boundaries
   * or collides with any part of its own body.
   * 
   * @param snake Reference to the snake to check
   * @param map Reference to the game map for boundary checking
   * @return true if collision occurred, false otherwise
   */
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Check if the snake has consumed food
   * 
   * Determines whether the snake's head position matches the current food position.
   * 
   * @param snake Reference to the snake to check
   * @param food Reference to the food to check against
   * @return true if food was consumed, false otherwise
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Update game state based on current conditions
   * 
   * Applies game rules to update the overall game state. This may include:
   * - Updating score
   * - Changing game difficulty
   * - Setting game over condition
   * 
   * @param snake Reference to the snake whose state affects game logic
   * @param food Reference to the food whose state affects game logic
   * @param map Reference to the map for boundary information
   * @param game_over Reference to boolean flag indicating game over state
   * @return true if game state was updated, false otherwise
   */
  bool UpdateGameState(const Snake& snake, const Food& food, const Map& map, bool& game_over) const;

 private:
  // No private members required for this implementation
};

#endif  // INCLUDE_RULES_H_